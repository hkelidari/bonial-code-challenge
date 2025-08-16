package com.hosseink.bonial.feature.brochure.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hosseink.bonial.core.domain.Result
import com.hosseink.bonial.core.domain.fold
import com.hosseink.bonial.core.ui.RestartableStateFlow
import com.hosseink.bonial.core.ui.restartableStateIn
import com.hosseink.bonial.feature.brochure.domain.GetBrochuresUseCase
import com.hosseink.bonial.feature.brochure.domain.model.Brochure
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

@HiltViewModel
class BrochureViewModel @Inject constructor(
    private val getBrochuresUseCase: GetBrochuresUseCase,
) : ViewModel() {

    val uiState: RestartableStateFlow<BrochureUiState> = flow {
        emit(getBrochuresUseCase().toUiState())
    }.restartableStateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = BrochureUiState.Loading
    )

    fun retry() {
        uiState.restart()
    }

    private fun Result<List<Brochure>>.toUiState(): BrochureUiState = fold(

        onSuccess = { brochures ->
            if (brochures.isEmpty()) {
                BrochureUiState.Empty
            } else {
                BrochureUiState.Success(brochures.toImmutableList())
            }
        },
        onError = { error ->
            BrochureUiState.Error(error)
        }
    )
}