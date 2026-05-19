package com.shishusneh.app.utils

import com.shishusneh.app.data.entity.GrowthRecordEntity

object GrowthStatus {
    fun label(record: GrowthRecordEntity?): String {
        if (record == null) return "Waiting for first entry"
        val expectedMinimum = 2.8f + record.month * 0.45f
        val expectedHealthy = 3.2f + record.month * 0.55f
        return when {
            record.weightKg >= expectedHealthy -> "Healthy Growth"
            record.weightKg >= expectedMinimum -> "Slightly Underweight"
            else -> "Needs Attention"
        }
    }
}
