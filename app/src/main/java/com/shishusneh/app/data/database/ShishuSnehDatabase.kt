package com.shishusneh.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.shishusneh.app.data.dao.BabyProfileDao
import com.shishusneh.app.data.dao.FeedingTipDao
import com.shishusneh.app.data.dao.GrowthDao
import com.shishusneh.app.data.dao.MilestoneDao
import com.shishusneh.app.data.dao.VaccinationDao
import com.shishusneh.app.data.entity.BabyProfileEntity
import com.shishusneh.app.data.entity.FeedingTipEntity
import com.shishusneh.app.data.entity.GrowthRecordEntity
import com.shishusneh.app.data.entity.MilestoneEntity
import com.shishusneh.app.data.entity.VaccinationRecordEntity

@Database(
    entities = [
        BabyProfileEntity::class,
        GrowthRecordEntity::class,
        VaccinationRecordEntity::class,
        FeedingTipEntity::class,
        MilestoneEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ShishuSnehDatabase : RoomDatabase() {
    abstract fun babyProfileDao(): BabyProfileDao
    abstract fun growthDao(): GrowthDao
    abstract fun vaccinationDao(): VaccinationDao
    abstract fun feedingTipDao(): FeedingTipDao
    abstract fun milestoneDao(): MilestoneDao
}
