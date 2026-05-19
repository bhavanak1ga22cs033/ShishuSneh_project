package com.shishusneh.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "growth_records")
data class GrowthRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val babyId: Long = 1L,
    val month: Int,
    val recordedAtEpochDay: Long,
    val weightKg: Float,
    val heightCm: Float,
    val headCircumferenceCm: Float
)
