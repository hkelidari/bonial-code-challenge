package com.hosseink.bonial.feature.brochure.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BrochureResponseDto(
    @SerialName("_embedded") val embeddedDto: EmbeddedDto,
)
