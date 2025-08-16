package com.hosseink.bonial.feature.brochure.data.network.model

import kotlinx.serialization.Serializable

@Serializable
data class ContentsDto(
    val contentType: ContentTypeDto,
    val content: ContentDto,
)
