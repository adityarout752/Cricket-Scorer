package com.example.crcketscorer.data.local

import androidx.room.TypeConverter
import java.util.Date

/**
 * Type converters for Room database.
 * Used to convert complex types to database-compatible types.
 */
class Converters {
    @TypeConverter
    fun fromDate(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun toDate(date: Date?): Long? {
        return date?.time
    }
}