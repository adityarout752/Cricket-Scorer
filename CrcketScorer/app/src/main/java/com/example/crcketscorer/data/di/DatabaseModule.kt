package com.example.crcketscorer.data.di

import android.content.Context
import androidx.room.Room
import com.example.crcketscorer.data.local.AppDatabase
import com.example.crcketscorer.data.local.SampleDao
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
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "cricket_scorer_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideSampleDao(database: AppDatabase): SampleDao {
        return database.sampleDao()
    }
}