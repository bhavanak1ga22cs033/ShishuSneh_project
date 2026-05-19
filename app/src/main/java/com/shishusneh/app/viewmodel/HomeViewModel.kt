package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.entity.BabyProfileEntity
import com.shishusneh.app.data.entity.FeedingTipEntity
import com.shishusneh.app.data.entity.GrowthRecordEntity
import com.shishusneh.app.data.entity.MilestoneEntity
import com.shishusneh.app.data.entity.VaccinationRecordEntity
import com.shishusneh.app.data.repository.ShishuSnehRepository
import com.shishusneh.app.utils.GrowthStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val profile: BabyProfileEntity? = null,
    val latestGrowth: GrowthRecordEntity? = null,
    val nextVaccine: VaccinationRecordEntity? = null,
    val tip: FeedingTipEntity? = null,
    val milestones: List<MilestoneEntity> = emptyList(),
    val growthStatus: String = "Waiting for first entry"
) {
    val milestoneProgress: Int
        get() = if (milestones.isEmpty()) 0 else (milestones.count { it.completed } * 100) / milestones.size
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: ShishuSnehRepository
) : ViewModel() {
    val uiState: StateFlow<HomeUiState> = combine(
        repository.profile,
        repository.latestGrowthRecord,
        repository.nextVaccine(LocalDate.now()),
        repository.feedingTips,
        repository.milestones
    ) { profile, growth, vaccine, tips, milestones ->
        HomeUiState(
            profile = profile,
            latestGrowth = growth,
            nextVaccine = vaccine,
            tip = tips.randomOrNull(),
            milestones = milestones,
            growthStatus = GrowthStatus.label(growth)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}
