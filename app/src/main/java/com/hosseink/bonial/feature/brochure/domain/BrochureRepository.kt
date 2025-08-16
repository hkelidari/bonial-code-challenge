package com.hosseink.bonial.feature.brochure.domain

import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.domain.model.Brochure

interface BrochureRepository {

    suspend fun fetchBrochures(): Result<List<Brochure>>
}