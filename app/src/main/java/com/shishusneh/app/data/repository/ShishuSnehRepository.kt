package com.shishusneh.app.data.repository

import com.shishusneh.app.data.dao.BabyProfileDao
import com.shishusneh.app.data.dao.FeedingTipDao
import com.shishusneh.app.data.dao.GrowthDao
import com.shishusneh.app.data.dao.MilestoneDao
import com.shishusneh.app.data.dao.VaccinationDao
import com.shishusneh.app.data.entity.BabyProfileEntity
import com.shishusneh.app.data.entity.GrowthRecordEntity
import com.shishusneh.app.data.entity.MilestoneEntity
import com.shishusneh.app.data.entity.VaccinationRecordEntity
import com.shishusneh.app.data.sample.SampleData
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class ShishuSnehRepository @Inject constructor(
    private val babyProfileDao: BabyProfileDao,
    private val growthDao: GrowthDao,
    private val vaccinationDao: VaccinationDao,
    private val feedingTipDao: FeedingTipDao,
    private val milestoneDao: MilestoneDao
) {
    val profile: Flow<BabyProfileEntity?> = babyProfileDao.observeProfile()
    val growthRecords: Flow<List<GrowthRecordEntity>> = growthDao.observeGrowthRecords()
    val latestGrowthRecord: Flow<GrowthRecordEntity?> = growthDao.observeLatestRecord()
    val vaccines: Flow<List<VaccinationRecordEntity>> = vaccinationDao.observeVaccines()
    val feedingTips = feedingTipDao.observeTips()
    val milestones: Flow<List<MilestoneEntity>> = milestoneDao.observeMilestones()

    fun nextVaccine(today: LocalDate = LocalDate.now()): Flow<VaccinationRecordEntity?> =
        vaccinationDao.observeNextDue(today.toEpochDay())

    suspend fun saveProfile(profile: BabyProfileEntity): List<VaccinationRecordEntity> {
        babyProfileDao.upsert(profile)
        vaccinationDao.clearForBaby()
        val vaccines = SampleData.vaccinesForDob(LocalDate.ofEpochDay(profile.dateOfBirthEpochDay))
        val ids = vaccinationDao.insertAll(vaccines)
        milestoneDao.clearForBaby()
        milestoneDao.insertAll(SampleData.milestones)
        seedFeedingTipsIfNeeded()
        return vaccines.zip(ids).map { (vaccine, id) -> vaccine.copy(id = id) }
    }

    suspend fun addGrowthRecord(record: GrowthRecordEntity) = growthDao.insert(record)

    suspend fun updateVaccine(vaccine: VaccinationRecordEntity, completed: Boolean) {
        vaccinationDao.update(
            vaccine.copy(
                completed = completed,
                completedAtEpochDay = if (completed) LocalDate.now().toEpochDay() else null
            )
        )
    }

    suspend fun toggleMilestone(milestone: MilestoneEntity, completed: Boolean) {
        milestoneDao.update(
            milestone.copy(
                completed = completed,
                completedAtEpochDay = if (completed) LocalDate.now().toEpochDay() else null
            )
        )
    }

    suspend fun seedFeedingTipsIfNeeded() {
        if (feedingTipDao.count() == 0) {
            feedingTipDao.insertAll(SampleData.feedingTips)
        }
    }
}
