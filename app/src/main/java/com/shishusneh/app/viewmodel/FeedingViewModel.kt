package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.entity.FeedingTipEntity
import com.shishusneh.app.data.repository.ShishuSnehRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class FeedingUiState(
    val tips: List<FeedingTipEntity> = emptyList(),
    val tipOfDay: FeedingTipEntity? = null
)

@HiltViewModel
class FeedingViewModel @Inject constructor(
    repository: ShishuSnehRepository
) : ViewModel() {
    val uiState: StateFlow<FeedingUiState> = repository.feedingTips
        .map { tips -> FeedingUiState(tips = tips, tipOfDay = tips.randomOrNull()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FeedingUiState())
}
