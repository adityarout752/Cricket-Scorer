package com.example.crcketscorer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for the sample table.
 * Entities represent database tables.
 */
@Entity(tableName = "sample_items")
data class SampleEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val timestamp: Long
)