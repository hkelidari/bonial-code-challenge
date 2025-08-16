package com.hosseink.bonial.feature.brochure.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.hosseink.bonial.R
import com.hosseink.bonial.core.ui.theme.BonialTheme
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import com.hosseink.bonial.feature.brochure.domain.model.BrochureType

@Composable
fun BrochureItem(
    brochure: Brochure,
    isLandscape: Boolean,
    modifier: Modifier = Modifier
) {

    val isFullWidth = brochure.type == BrochureType.PREMIUM
    val aspectRatio = when {
        isLandscape && isFullWidth -> 4.0f    // Landscape, full-width item
        isLandscape && !isFullWidth -> 1.5f   // Landscape, normal item
        !isLandscape && isFullWidth -> 2.5f   // Portrait, full-width item
        else -> 1.0f                          // Portrait, normal item
    }

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(brochure.imageUrl)
                    .crossfade(true)
                    .build(),
                placeholder = painterResource(R.drawable.ic_placeholder),
                error = painterResource(R.drawable.ic_placeholder),
                contentDescription = stringResource(
                    R.string.image_content_description,
                    brochure.retailerName
                ),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(aspectRatio)
            )

            Text(
                text = brochure.retailerName,
                fontWeight = Bold,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }

}

@Preview
@Composable
fun BrochureItemPreview() {
    val brochure = Brochure(
        id = "1",
        type = BrochureType.NORMAL,
        retailerName = "Retailer Name",
        imageUrl = ""
    )
    BonialTheme {
        BrochureItem(brochure = brochure, isLandscape = false)
    }
}
