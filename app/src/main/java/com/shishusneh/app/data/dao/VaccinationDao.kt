package com.shishusneh.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.shishusneh.app.data.entity.VaccinationRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VaccinationDao {
    @Query("SELECT * FROM vaccination_records WHERE babyId = :babyId ORDER BY dueDateEpochDay ASC")
    fun observeVaccines(babyId: Long = 1L): Flow<List<VaccinationRecordEntity>>

    @Query("SELECT * FROM vaccination_records WHERE babyId = :babyId AND completed = 0 AND dueDateEpochDay >= :todayEpochDay ORDER BY dueDateEpochDay ASC LIMIT 1")
    fun observeNextDue(todayEpochDay: Long, babyId: Long = 1L): Flow<VaccinationRecordEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vaccines: List<VaccinationRecordEntity>): List<Long>

    @Update
    suspend fun update(vaccine: VaccinationRecordEntity)

    @Query("DELETE FROM vaccination_records WHERE babyId = :babyId")
    suspend fun clearForBaby(babyId: Long = 1L)
}
