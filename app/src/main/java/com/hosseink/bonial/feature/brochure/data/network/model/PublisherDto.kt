package com.hosseink.bonial.feature.brochure.data.network.model

import kotlinx.serialization.Serializable

@Serializable
data class PublisherDto(
    val id: String,
    val name: String,
)
