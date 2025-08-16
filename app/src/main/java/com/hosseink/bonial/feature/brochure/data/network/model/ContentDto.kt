package com.hosseink.bonial.feature.brochure.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ContentDto(
    @SerialName("contentId") val id: String,
    val brochureImage: String?,
    val publisher: PublisherDto,
)
