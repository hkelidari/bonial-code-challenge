package com.hosseink.bonial.feature.brochure.domain.model

data class Brochure(
    val id: String,
    val type: BrochureType,
    val retailerName: String,
    val imageUrl: String,
)
