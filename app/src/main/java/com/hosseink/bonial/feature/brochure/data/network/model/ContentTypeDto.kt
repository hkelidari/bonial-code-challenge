package com.hosseink.bonial.feature.brochure.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class ContentTypeDto(val value: String) {
    @SerialName("brochure")
    BROCHURE("brochure"),

    @SerialName("brochurePremium")
    BROCHURE_PREMIUM("brochurePremium"),
}
