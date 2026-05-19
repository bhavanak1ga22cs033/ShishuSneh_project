package com.shishusneh.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.entity.GrowthRecordEntity
import com.shishusneh.app.data.repository.ShishuSnehRepository
import com.shishusneh.app.utils.GrowthStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GrowthEntryState(
    val month: String = "",
    val weight: String = "",
    val height: String = "",
    val head: String = "",
    val error: String? = null
)

data class GrowthUiState(
    val records: List<GrowthRecordEntity> = emptyList(),
    val entry: GrowthEntryState = GrowthEntryState(),
    val status: String = "Waiting for first entry"
)

@HiltViewModel
class GrowthViewModel @Inject constructor(
    private val repository: ShishuSnehRepository
) : ViewModel() {
    private val entry = MutableStateFlow(GrowthEntryState())

    val uiState: StateFlow<GrowthUiState> = combine(repository.growthRecords, entry) { records, entry ->
        GrowthUiState(records = records, entry = entry, status = GrowthStatus.label(records.maxByOrNull { it.month }))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GrowthUiState())

    fun updateMonth(value: String) = entry.update { it.copy(month = value, error = null) }
    fun updateWeight(value: String) = entry.update { it.copy(weight = value, error = null) }
    fun updateHeight(value: String) = entry.update { it.copy(height = value, error = null) }
    fun updateHead(value: String) = entry.update { it.copy(head = value, error = null) }

    fun addRecord() {
        val current = entry.value
        val month = current.month.toIntOrNull()
        val weight = current.weight.toFloatOrNull()
        val height = current.height.toFloatOrNull()
        val head = current.head.toFloatOrNull()
        if (month == null || weight == null || height == null || head == null) {
            entry.update { it.copy(error = "Enter valid month, weight, height and head circumference.") }
            return
        }
        viewModelScope.launch {
            repository.addGrowthRecord(
                GrowthRecordEntity(
                    month = month,
                    recordedAtEpochDay = LocalDate.now().toEpochDay(),
                    weightKg = weight,
                    heightCm = height,
                    headCircumferenceCm = head
                )
            )
            entry.value = GrowthEntryState()
        }
    }
}
