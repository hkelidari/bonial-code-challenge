package com.hosseink.bonial.feature.brochure.ui

import com.hosseink.bonial.core.domain.NetworkError
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import kotlinx.collections.immutable.ImmutableList

sealed interface BrochureUiState {

    data object Loading : BrochureUiState
    data class Success(val brochures: ImmutableList<Brochure>) : BrochureUiState
    data class Error(val message: NetworkError) : BrochureUiState
    data object Empty : BrochureUiState
}