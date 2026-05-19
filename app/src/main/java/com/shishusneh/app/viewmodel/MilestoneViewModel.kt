package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.entity.MilestoneEntity
import com.shishusneh.app.data.repository.ShishuSnehRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MilestoneUiState(
    val milestones: List<MilestoneEntity> = emptyList()
) {
    val completedCount: Int get() = milestones.count { it.completed }
    val progress: Int get() = if (milestones.isEmpty()) 0 else completedCount * 100 / milestones.size
}

@HiltViewModel
class MilestoneViewModel @Inject constructor(
    private val repository: ShishuSnehRepository
) : ViewModel() {
    val uiState: StateFlow<MilestoneUiState> = repository.milestones
        .map { MilestoneUiState(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MilestoneUiState())

    fun toggle(milestone: MilestoneEntity, completed: Boolean) {
        viewModelScope.launch {
            repository.toggleMilestone(milestone, completed)
        }
    }
}
