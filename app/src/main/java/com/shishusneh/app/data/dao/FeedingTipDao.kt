package com.shishusneh.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.shishusneh.app.data.entity.FeedingTipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FeedingTipDao {
    @Query("SELECT * FROM feeding_tips ORDER BY id ASC")
    fun observeTips(): Flow<List<FeedingTipEntity>>

    @Query("SELECT COUNT(*) FROM feeding_tips")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tips: List<FeedingTipEntity>)
}
