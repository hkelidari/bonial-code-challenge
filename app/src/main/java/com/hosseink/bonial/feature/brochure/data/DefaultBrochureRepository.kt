package com.hosseink.bonial.feature.brochure.data

import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.core.domain.map
import com.hosseink.bonial.feature.brochure.data.network.datasource.BrochureNetworkDataSource
import com.hosseink.bonial.feature.brochure.data.network.toBrochures
import com.hosseink.bonial.feature.brochure.domain.BrochureRepository
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import javax.inject.Inject

class DefaultBrochureRepository @Inject constructor(
    private val brochureNetworkDataSource: BrochureNetworkDataSource,
) : BrochureRepository {

    override suspend fun fetchBrochures(): Result<List<Brochure>> {

        val result = brochureNetworkDataSource.getBrochures()

        return result.map { brochureResponseDto ->
            brochureResponseDto.embeddedDto.contents.toBrochures()
        }
    }

}