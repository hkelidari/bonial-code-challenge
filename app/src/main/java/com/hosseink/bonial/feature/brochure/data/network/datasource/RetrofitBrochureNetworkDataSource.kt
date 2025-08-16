package com.hosseink.bonial.feature.brochure.data.network.datasource

import com.hosseink.bonial.core.data.SafeNetworkCall
import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.data.network.BrochureApi
import com.hosseink.bonial.feature.brochure.data.network.model.BrochureResponseDto
import javax.inject.Inject

class RetrofitBrochureNetworkDataSource @Inject constructor(
    private val brochureApi: BrochureApi,
    private val safeNetworkCall: SafeNetworkCall,
) : BrochureNetworkDataSource {

    override suspend fun getBrochures(): Result<BrochureResponseDto> {

        return safeNetworkCall.execute { brochureApi.getBrochures() }
    }
}