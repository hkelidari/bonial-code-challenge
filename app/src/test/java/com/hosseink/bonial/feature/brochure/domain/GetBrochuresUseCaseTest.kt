package com.hosseink.bonial.feature.brochure.domain

import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.domain.model.brochure1
import com.hosseink.bonial.feature.brochure.domain.model.brochure2
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetBrochuresUseCaseTest {

    private val mockBrochureRepository: BrochureRepository = mockk()
    private lateinit var getBrochuresUseCase: GetBrochuresUseCase

    @Before
    fun setUp() {

        getBrochuresUseCase = GetBrochuresUseCase(mockBrochureRepository)

    }

    @Test
    fun `returns Success with brochures`() = runTest {

        val brochures = listOf(brochure1, brochure2)

        val expectedResult = Result.Success(brochures)

        coEvery { mockBrochureRepository.fetchBrochures() } returns expectedResult

        val actualResult = getBrochuresUseCase()

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun `returns Error on failure`() = runTest {

        val expectedResult = Result.Error(NetworkError.NO_INTERNET)

        coEvery { mockBrochureRepository.fetchBrochures() } returns expectedResult

        val actualResult = getBrochuresUseCase()

        assertEquals(expectedResult, actualResult)
    }
}