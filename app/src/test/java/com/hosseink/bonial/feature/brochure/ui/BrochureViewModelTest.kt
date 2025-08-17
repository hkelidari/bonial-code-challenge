package com.hosseink.bonial.feature.brochure.ui

import app.cash.turbine.test
import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.domain.GetBrochuresUseCase
import com.hosseink.bonial.feature.brochure.domain.model.brochure1
import com.hosseink.bonial.feature.brochure.domain.model.brochure2
import com.hosseink.bonial.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class BrochureViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val mockGetBrochuresUseCase: GetBrochuresUseCase = mockk()
    private lateinit var brochureViewModel: BrochureViewModel

    @Before
    fun setUp() {

        brochureViewModel = BrochureViewModel(mockGetBrochuresUseCase)
    }

    @Test
    fun `uiState initially is Loading`() = runTest {

        assertEquals(BrochureUiState.Loading, brochureViewModel.uiState.value)
    }

    @Test
    fun `uiState emits Success with brochures`() = runTest {

        val brochures = listOf(brochure1, brochure2)

        val expectedState = BrochureUiState.Success(brochures.toImmutableList())

        coEvery { mockGetBrochuresUseCase() } returns Result.Success(brochures)

        brochureViewModel.uiState.test {

            assertEquals(expectedState, awaitItem())

            cancelAndConsumeRemainingEvents()
        }

        coVerify(exactly = 1) { mockGetBrochuresUseCase() }
    }

    @Test
    fun `uiState emits Empty when brochures list is empty`() = runTest {

        val expectedState = BrochureUiState.Empty

        coEvery { mockGetBrochuresUseCase() } returns Result.Success(emptyList())

        brochureViewModel.uiState.test {

            assertEquals(expectedState, awaitItem())

            cancelAndConsumeRemainingEvents()
        }

        coVerify(exactly = 1) { mockGetBrochuresUseCase() }
    }

    @Test
    fun `uiState emits Error on failure`() = runTest {

        val networkError = NetworkError.NO_INTERNET

        val expectedState = BrochureUiState.Error(networkError)

        coEvery { mockGetBrochuresUseCase() } returns Result.Error(networkError)

        brochureViewModel.uiState.test {

            assertEquals(expectedState, awaitItem())

            cancelAndConsumeRemainingEvents()
        }

        coVerify(exactly = 1) { mockGetBrochuresUseCase() }
    }

    @Test
    fun `retry calls restart on uiState`() = runTest {

        val networkError = NetworkError.NO_INTERNET
        val brochures = listOf(brochure1, brochure2)

        val expectedErrorState = BrochureUiState.Error(networkError)
        val expectedSuccessState = BrochureUiState.Success(brochures.toImmutableList())

        coEvery { mockGetBrochuresUseCase() } returns
                Result.Error(networkError) andThen Result.Success(brochures)


        brochureViewModel.uiState.test {

            assertEquals(expectedErrorState, awaitItem())

            brochureViewModel.retry()

            assertEquals(BrochureUiState.Loading, awaitItem())
            assertEquals(expectedSuccessState, awaitItem())

            cancelAndConsumeRemainingEvents()
        }

        coVerify(exactly = 2) { mockGetBrochuresUseCase() }
    }

    @Test
    fun `retry multiple times quickly reflects the latest attempt's outcome`() = runTest {

        val networkError1 = NetworkError.NO_INTERNET
        val networkError2 = NetworkError.UNKNOWN
        val brochures = listOf(brochure1, brochure2)

        val expectedErrorState1 = BrochureUiState.Error(networkError1)
        val expectedErrorState2 = BrochureUiState.Error(networkError2)
        val expectedSuccessState = BrochureUiState.Success(brochures.toImmutableList())

        coEvery { mockGetBrochuresUseCase() } returnsMany listOf(
            Result.Error(networkError1),
            Result.Error(networkError2),
            Result.Success(brochures)
        )

        brochureViewModel.uiState.test {

            assertEquals(expectedErrorState1, awaitItem())

            brochureViewModel.retry()
            assertEquals(BrochureUiState.Loading, awaitItem())
            assertEquals(expectedErrorState2, awaitItem())

            brochureViewModel.retry()
            assertEquals(BrochureUiState.Loading, awaitItem())
            assertEquals(expectedSuccessState, awaitItem())

            cancelAndConsumeRemainingEvents()

        }

        coVerify(exactly = 3) { mockGetBrochuresUseCase() }
    }
}