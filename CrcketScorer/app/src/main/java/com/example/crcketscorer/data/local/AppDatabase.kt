package com.example.crcketscorer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.crcketscorer.data.local.entity.SampleEntity

/**
 * Room database for the application.
 * Defines the database configuration and entities.
 */
@Database(
    entities = [SampleEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    /**
     * Provides access to the SampleDao.
     */
    abstract fun sampleDao(): SampleDao
}