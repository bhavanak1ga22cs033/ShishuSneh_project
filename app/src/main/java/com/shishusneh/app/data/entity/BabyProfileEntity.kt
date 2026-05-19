package com.shishusneh.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "baby_profiles")
data class BabyProfileEntity(
    @PrimaryKey val id: Long = 1L,
    val motherName: String,
    val babyName: String,
    val gender: String,
    val dateOfBirthEpochDay: Long,
    val birthWeightKg: Float,
    val birthHeightCm: Float,
    val createdAtMillis: Long = System.currentTimeMillis()
)
