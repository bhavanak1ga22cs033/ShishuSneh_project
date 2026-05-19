package com.shishusneh.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.shishusneh.app.data.entity.GrowthRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GrowthDao {
    @Query("SELECT * FROM growth_records WHERE babyId = :babyId ORDER BY month ASC")
    fun observeGrowthRecords(babyId: Long = 1L): Flow<List<GrowthRecordEntity>>

    @Query("SELECT * FROM growth_records WHERE babyId = :babyId ORDER BY month DESC LIMIT 1")
    fun observeLatestRecord(babyId: Long = 1L): Flow<GrowthRecordEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: GrowthRecordEntity)

    @Query("DELETE FROM growth_records WHERE id = :id")
    suspend fun delete(id: Long)
}
