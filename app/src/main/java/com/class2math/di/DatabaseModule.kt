package com.class2math.di

import android.content.Context
import androidx.room.Room
import com.class2math.data.local.database.Class2MathDatabase
import com.class2math.data.local.database.dao.AchievementDao
import com.class2math.data.local.database.dao.ChallengeDao
import com.class2math.data.local.database.dao.EconomyDao
import com.class2math.data.local.database.dao.GameDao
import com.class2math.data.local.database.dao.ProfileDao
import com.class2math.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class2MathDatabase =
        Room.databaseBuilder(context, Class2MathDatabase::class.java, "class2math.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class2MathDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class2MathDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class2MathDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class2MathDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class2MathDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class2MathDatabase): ProfileDao = db.profileDao()
}
