package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.entity.VaccinationRecordEntity
import com.shishusneh.app.data.repository.ShishuSnehRepository
import com.shishusneh.app.worker.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class VaccineViewModel @Inject constructor(
    private val repository: ShishuSnehRepository,
    private val reminderScheduler: ReminderScheduler
) : ViewModel() {
    val vaccines: StateFlow<List<VaccinationRecordEntity>> = repository.vaccines
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun toggle(vaccine: VaccinationRecordEntity, completed: Boolean) {
        viewModelScope.launch {
            repository.updateVaccine(vaccine, completed)
            if (completed) {
                reminderScheduler.cancelVaccinationReminder(vaccine.id)
            } else {
                reminderScheduler.scheduleVaccinationReminders(vaccines.value)
            }
        }
    }
}
