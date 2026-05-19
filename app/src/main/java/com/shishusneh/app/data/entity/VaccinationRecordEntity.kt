package com.shishusneh.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vaccination_records")
data class VaccinationRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val babyId: Long = 1L,
    val vaccineName: String,
    val dueDateEpochDay: Long,
    val diseasePrevented: String,
    val completed: Boolean = false,
    val completedAtEpochDay: Long? = null
)
