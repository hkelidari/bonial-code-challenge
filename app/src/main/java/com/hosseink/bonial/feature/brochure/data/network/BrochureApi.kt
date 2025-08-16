package com.hosseink.bonial.feature.brochure.data.network

import com.hosseink.bonial.feature.brochure.data.network.model.BrochureResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface BrochureApi {

    @GET("shelf.json")
    suspend fun getBrochures(): Response<BrochureResponseDto>
}