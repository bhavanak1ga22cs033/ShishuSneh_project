package com.shishusneh.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "milestones")
data class MilestoneEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val babyId: Long = 1L,
    val title: String,
    val description: String,
    val targetStartWeek: Int,
    val targetEndWeek: Int,
    val completed: Boolean = false,
    val completedAtEpochDay: Long? = null
)
