package com.shishusneh.app.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.shishusneh.app.data.entity.BabyProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BabyProfileDao {
    @Query("SELECT * FROM baby_profiles WHERE id = 1 LIMIT 1")
    fun observeProfile(): Flow<BabyProfileEntity?>

    @Query("SELECT * FROM baby_profiles WHERE id = 1 LIMIT 1")
    suspend fun getProfile(): BabyProfileEntity?

    @Upsert
    suspend fun upsert(profile: BabyProfileEntity)
}
