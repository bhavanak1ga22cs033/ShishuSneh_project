package com.shishusneh.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "feeding_tips")
data class FeedingTipEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ageRangeMonths: String,
    val category: String,
    val tip: String
)
