package com.shishusneh.app.di

import android.content.Context
import androidx.room.Room
import com.shishusneh.app.data.database.ShishuSnehDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ShishuSnehDatabase =
        Room.databaseBuilder(context, ShishuSnehDatabase::class.java, "shishu_sneh.db")
            .build()

    @Provides fun provideBabyProfileDao(database: ShishuSnehDatabase) = database.babyProfileDao()
    @Provides fun provideGrowthDao(database: ShishuSnehDatabase) = database.growthDao()
    @Provides fun provideVaccinationDao(database: ShishuSnehDatabase) = database.vaccinationDao()
    @Provides fun provideFeedingTipDao(database: ShishuSnehDatabase) = database.feedingTipDao()
    @Provides fun provideMilestoneDao(database: ShishuSnehDatabase) = database.milestoneDao()
}
