package com.hosseink.bonial.feature.brochure.data.network

import com.hosseink.bonial.feature.brochure.data.network.model.ContentTypeDto
import com.hosseink.bonial.feature.brochure.data.network.model.ContentsDto
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import com.hosseink.bonial.feature.brochure.domain.model.BrochureType

fun ContentsDto.toBrochure() = Brochure(
    id = content.id,
    type = contentType.toBrochureType(),
    retailerName = content.publisher.name,
    imageUrl = content.brochureImage.orEmpty(),
)

private fun ContentTypeDto.toBrochureType() =
    when (this) {
        ContentTypeDto.BROCHURE -> BrochureType.NORMAL
        ContentTypeDto.BROCHURE_PREMIUM -> BrochureType.PREMIUM
    }

fun List<ContentsDto>.toBrochures() = map { it.toBrochure() }