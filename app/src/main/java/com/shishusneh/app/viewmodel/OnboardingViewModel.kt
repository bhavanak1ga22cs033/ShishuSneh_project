package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.entity.BabyProfileEntity
import com.shishusneh.app.data.repository.ShishuSnehRepository
import com.shishusneh.app.utils.DateUtils
import com.shishusneh.app.worker.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingUiState(
    val motherName: String = "",
    val babyName: String = "",
    val gender: String = "Girl",
    val dob: String = "",
    val birthWeight: String = "",
    val birthHeight: String = "",
    val error: String? = null,
    val saved: Boolean = false
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val repository: ShishuSnehRepository,
    private val reminderScheduler: ReminderScheduler
) : ViewModel() {
    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState

    fun updateMotherName(value: String) = _uiState.update { it.copy(motherName = value, error = null) }
    fun updateBabyName(value: String) = _uiState.update { it.copy(babyName = value, error = null) }
    fun updateGender(value: String) = _uiState.update { it.copy(gender = value, error = null) }
    fun updateDob(value: String) = _uiState.update { it.copy(dob = value, error = null) }
    fun updateBirthWeight(value: String) = _uiState.update { it.copy(birthWeight = value, error = null) }
    fun updateBirthHeight(value: String) = _uiState.update { it.copy(birthHeight = value, error = null) }

    fun save() {
        val state = _uiState.value
        val dob = DateUtils.parseDate(state.dob)
        val weight = state.birthWeight.toFloatOrNull()
        val height = state.birthHeight.toFloatOrNull()
        if (state.motherName.isBlank() || state.babyName.isBlank() || dob == null || weight == null || height == null) {
            _uiState.update { it.copy(error = "Please enter all details. Date format: YYYY-MM-DD") }
            return
        }
        viewModelScope.launch {
            val vaccines = repository.saveProfile(
                BabyProfileEntity(
                    motherName = state.motherName.trim(),
                    babyName = state.babyName.trim(),
                    gender = state.gender,
                    dateOfBirthEpochDay = dob.toEpochDay(),
                    birthWeightKg = weight,
                    birthHeightCm = height
                )
            )
            reminderScheduler.scheduleVaccinationReminders(vaccines)
            reminderScheduler.scheduleDailyHealthReminders()
            _uiState.update { it.copy(saved = true) }
        }
    }
}
