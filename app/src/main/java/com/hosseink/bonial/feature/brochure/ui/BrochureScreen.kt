package com.hosseink.bonial.feature.brochure.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowHeightSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hosseink.bonial.R
import com.hosseink.bonial.core.ui.LocalWindowSize
import com.hosseink.bonial.core.ui.WindowSize
import com.hosseink.bonial.core.ui.asString
import com.hosseink.bonial.core.ui.theme.BonialTheme
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import com.hosseink.bonial.feature.brochure.domain.model.BrochureType
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrochureScreen(
    viewModel: BrochureViewModel = hiltViewModel(),
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
                title = {
                    Text(text = stringResource(R.string.brochure_screen_title))
                })
        }
    ) { innerPadding ->
        BrochureContent(
            uiState,
            onRetry = viewModel::retry,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun BrochureContent(
    uiState: BrochureUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = uiState,
        /*
         * Key on the state's class. This animates between state (e.g. Loading -> Success), but
         * prevents re-animating when data inside a state is updated.
         */
        contentKey = { state -> state::class },
        transitionSpec = {
            (slideInVertically { height -> height / 2 } + fadeIn())
                .togetherWith(slideOutVertically { height -> -height / 2 } + fadeOut())
                .using(
                    // Make sure the size of the container smoothly animates
                    SizeTransform(clip = true)
                )
        }
    ) { state ->
        when (state) {

            is BrochureUiState.Loading -> {
                BrochureLoading(modifier)
            }

            is BrochureUiState.Error -> {
                BrochureError(
                    message = state.message.asString(),
                    onRetry = onRetry,
                    modifier = modifier
                )
            }

            is BrochureUiState.Success -> {
                BrochureList(
                    brochures = state.brochures,
                    modifier = modifier
                )
            }

            is BrochureUiState.Empty -> {
                BrochureEmpty(modifier)
            }
        }
    }
}

@Composable
fun BrochureLoading(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("BrochureLoadingIndicator"),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun BrochureError(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .testTag("ErrorMessageText")
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onRetry,
                modifier = Modifier.testTag("RetryButton")
            ) {
                Text(text = stringResource(R.string.try_again))
            }
        }
    }
}

@Composable
fun BrochureEmpty(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = stringResource(R.string.no_brochures_result),
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .testTag("EmptyStateText")
            )
        }
    }
}

@Composable
fun BrochureList(
    brochures: ImmutableList<Brochure>,
    modifier: Modifier = Modifier
) {

    val windowSize = LocalWindowSize.current
    val isLandscape = windowSize.width == WindowWidthSizeClass.Expanded
    val columnCount = if (isLandscape) 3 else 2

    LazyVerticalGrid(
        columns = GridCells.Fixed(columnCount),
        modifier = modifier.testTag("BrochureGrid"),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = brochures,
            key = { brochure -> brochure.id },
            span = { brochure ->

                val spanCount = if (brochure.type == BrochureType.PREMIUM) {
                    columnCount // Full width
                } else {
                    1 // Single column
                }

                GridItemSpan(spanCount)
            }
        ) { brochure ->
            BrochureItem(
                brochure = brochure,
                isLandscape = isLandscape,
                modifier = Modifier.testTag("BrochureItem_${brochure.id}")
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BrochureLoadingPreview() {

    BonialTheme {
        BrochureLoading()
    }
}

@Preview(showBackground = true)
@Composable
fun BrochureErrorPreview() {

    BonialTheme {
        BrochureError(
            message = "Something went wrong!",
            onRetry = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BrochureEmptyPreview() {

    BonialTheme {
        BrochureEmpty()
    }
}

@Preview(showBackground = true)
@Composable
fun BrochureListPreview() {

    val brochures = listOf(
        Brochure(
            id = "1",
            type = BrochureType.NORMAL,
            retailerName = "Retailer 1",
            imageUrl = ""
        ),
        Brochure(
            id = "2",
            type = BrochureType.NORMAL,
            retailerName = "Retailer 2",
            imageUrl = ""
        ),
        Brochure(
            id = "3",
            type = BrochureType.PREMIUM,
            retailerName = "Retailer 3",
            imageUrl = ""
        )
    ).toImmutableList()

    BonialTheme {
        BrochureList(brochures = brochures)
    }
}

@Preview(
    showBackground = true,
    widthDp = 840, heightDp = 500
)
@Composable
fun BrochureListLandscapePreview() {

    val brochures = listOf(
        Brochure(
            id = "1",
            type = BrochureType.NORMAL,
            retailerName = "Retailer 1",
            imageUrl = ""
        ),
        Brochure(
            id = "2",
            type = BrochureType.NORMAL,
            retailerName = "Retailer 2",
            imageUrl = ""
        ),
        Brochure(
            id = "3",
            type = BrochureType.NORMAL,
            retailerName = "Retailer 3",
            imageUrl = ""
        ),
        Brochure(
            id = "4",
            type = BrochureType.PREMIUM,
            retailerName = "Retailer 4",
            imageUrl = ""
        )
    ).toImmutableList()

    BonialTheme {
        val expandedWindowSize = WindowSize(
            width = WindowWidthSizeClass.Expanded,
            height = WindowHeightSizeClass.Compact
        )
        CompositionLocalProvider(LocalWindowSize provides expandedWindowSize) {
            BrochureList(brochures = brochures)
        }
    }
}