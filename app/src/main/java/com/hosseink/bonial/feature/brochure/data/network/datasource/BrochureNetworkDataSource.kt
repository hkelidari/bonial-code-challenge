package com.hosseink.bonial.feature.brochure.data.network.datasource

import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.data.network.model.BrochureResponseDto

interface BrochureNetworkDataSource {

    suspend fun getBrochures(): Result<BrochureResponseDto>
}