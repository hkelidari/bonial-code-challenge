package com.hosseink.bonial.feature.brochure.data

import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.data.network.datasource.BrochureNetworkDataSource
import com.hosseink.bonial.feature.brochure.data.network.model.BrochureResponseDto
import com.hosseink.bonial.feature.brochure.data.network.model.EmbeddedDto
import com.hosseink.bonial.feature.brochure.data.network.model.contentsDto1
import com.hosseink.bonial.feature.brochure.data.network.model.contentsDto2
import com.hosseink.bonial.feature.brochure.domain.BrochureRepository
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import com.hosseink.bonial.feature.brochure.domain.model.brochure1
import com.hosseink.bonial.feature.brochure.domain.model.brochure2
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class DefaultBrochureRepositoryTest {

    private val mockBrochureNetworkDataSource: BrochureNetworkDataSource = mockk()
    private lateinit var brochureRepository: BrochureRepository

    @Before
    fun setUp() {

        brochureRepository = DefaultBrochureRepository(mockBrochureNetworkDataSource)
    }

    @Test
    fun `fetchBrochures returns Success with mapped brochures`() = runTest {

        val brochureResponseDto = BrochureResponseDto(
            embeddedDto = EmbeddedDto(
                contents = listOf(
                    contentsDto1,
                    contentsDto2
                )
            )
        )

        val expectedResult = Result.Success(listOf(brochure1, brochure2))

        coEvery { mockBrochureNetworkDataSource.getBrochures() } returns
                Result.Success(brochureResponseDto)

        val actualResult = brochureRepository.fetchBrochures()

        assertEquals(expectedResult, actualResult)
    }


    @Test
    fun `fetchBrochures returns Success with empty list when network data source returns empty`() =
        runTest {

            val brochureResponseDto = BrochureResponseDto(
                embeddedDto = EmbeddedDto(
                    contents = emptyList()
                )
            )

            val expectedResult = Result.Success(emptyList<Brochure>())

            coEvery { mockBrochureNetworkDataSource.getBrochures() } returns
                    Result.Success(brochureResponseDto)

            val actualResult = brochureRepository.fetchBrochures()

            assertEquals(expectedResult, actualResult)
        }

    @Test
    fun `fetchBrochures returns Error when network data source returns error`() = runTest {

        val expectedResult = Result.Error(NetworkError.NO_INTERNET)

        coEvery { mockBrochureNetworkDataSource.getBrochures() } returns expectedResult

        val actualResult = brochureRepository.fetchBrochures()

        assertEquals(expectedResult, actualResult)
    }
}