package com.hosseink.bonial.feature.brochure.ui

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.hosseink.bonial.R
import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.core.ui.theme.BonialTheme
import com.hosseink.bonial.feature.brochure.domain.model.brochure1
import com.hosseink.bonial.feature.brochure.domain.model.brochure2
import io.mockk.mockk
import io.mockk.verify
import kotlinx.collections.immutable.toImmutableList
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrochureScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()
    private lateinit var context: Context

    @Before
    fun setup() {

        context = ApplicationProvider.getApplicationContext()
    }

    @Test
    fun brochureContent_whenStateIsLoading_showsLoadingIndicator() {

        composeTestRule.setContent {
            BonialTheme {
                BrochureContent(
                    uiState = BrochureUiState.Loading,
                    onRetry = {}
                )
            }
        }

        composeTestRule.onNodeWithTag("BrochureLoadingIndicator").assertIsDisplayed()
    }

    @Test
    fun brochureContent_whenStateIsError_showsErrorMessageAndRetryButton() {

        val errorMessage = context.getString(R.string.error_no_internet)
        val mockOnRetry: () -> Unit = mockk(relaxed = true)

        composeTestRule.setContent {
            BonialTheme {
                BrochureContent(
                    uiState = BrochureUiState.Error(NetworkError.NO_INTERNET),
                    onRetry = mockOnRetry
                )
            }
        }

        composeTestRule.onNodeWithTag("ErrorMessageText").assertIsDisplayed()
            .assertTextEquals(errorMessage)
        composeTestRule.onNodeWithTag("RetryButton").assertIsDisplayed().assertIsEnabled()

        composeTestRule.onNodeWithTag("RetryButton").performClick()
        verify(exactly = 1) { mockOnRetry() }
    }

    @Test
    fun brochureContent_whenStateIsEmpty_showsEmptyMessage() {

        val emptyMessage = context.getString(R.string.no_brochures_result)

        composeTestRule.setContent {
            BonialTheme {
                BrochureContent(
                    uiState = BrochureUiState.Empty,
                    onRetry = {}
                )
            }
        }

        composeTestRule.onNodeWithTag("EmptyStateText").assertIsDisplayed()
            .assertTextEquals(emptyMessage)
    }

    @Test
    fun brochureContent_whenStateIsSuccess_showsBrochures() {

        val brochures = listOf(brochure1, brochure2).toImmutableList()
        val brochure1Desc =
            context.getString(
                R.string.image_content_description,
                brochure1.retailerName
            )
        val brochure2Desc =
            context.getString(
                R.string.image_content_description,
                brochure2.retailerName
            )

        composeTestRule.setContent {
            BonialTheme {
                BrochureContent(
                    uiState = BrochureUiState.Success(brochures),
                    onRetry = {}
                )
            }
        }

        val gridWidth = composeTestRule
            .onNodeWithTag("BrochureGrid")
            .getBoundsInRoot()
            .width

        val fullSpanWidth = gridWidth - (16.dp * 2)

        composeTestRule.onNodeWithText(brochure1.retailerName).assertIsDisplayed()
        composeTestRule.onNodeWithText(brochure2.retailerName).assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription(brochure1Desc).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(brochure2Desc).assertIsDisplayed()

        // Assert that the premium brochure has the full-span width
        composeTestRule.onNodeWithTag("BrochureItem_${brochure2.id}")
            .assertWidthIsEqualTo(fullSpanWidth)
    }
}