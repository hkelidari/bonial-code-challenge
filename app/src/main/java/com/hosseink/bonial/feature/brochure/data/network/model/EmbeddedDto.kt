package com.hosseink.bonial.feature.brochure.data.network.model

import com.hosseink.bonial.feature.brochure.data.network.BrochureContentsListSerializer
import kotlinx.serialization.Serializable

@Serializable
data class EmbeddedDto(
    @Serializable(with = BrochureContentsListSerializer::class)
    val contents: List<ContentsDto>,
)
