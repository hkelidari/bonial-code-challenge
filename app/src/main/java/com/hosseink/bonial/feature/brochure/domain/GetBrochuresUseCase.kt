package com.hosseink.bonial.feature.brochure.domain

import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import javax.inject.Inject

class GetBrochuresUseCase @Inject constructor(
    private val brochureRepository: BrochureRepository,
) {

    suspend operator fun invoke(): Result<List<Brochure>> = brochureRepository.fetchBrochures()
}