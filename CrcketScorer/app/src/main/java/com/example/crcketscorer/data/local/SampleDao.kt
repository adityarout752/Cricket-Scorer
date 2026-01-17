package com.example.crcketscorer.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.crcketscorer.data.local.entity.SampleEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for SampleEntity.
 * Defines database operations for the sample table.
 */
@Dao
interface SampleDao {
    /**
     * Get all items ordered by timestamp descending.
     */
    @Query("SELECT * FROM sample_items ORDER BY timestamp DESC")
    fun getAllItems(): Flow<List<SampleEntity>>

    /**
     * Get a specific item by ID.
     */
    @Query("SELECT * FROM sample_items WHERE id = :id")
    fun getItemById(id: String): Flow<SampleEntity?>

    /**
     * Insert a new item.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: SampleEntity)

    /**
     * Update an existing item.
     */
    @Update
    suspend fun updateItem(item: SampleEntity)

    /**
     * Delete an item by ID.
     */
    @Query("DELETE FROM sample_items WHERE id = :id")
    suspend fun deleteItem(id: String)

    /**
     * Delete all items.
     */
    @Query("DELETE FROM sample_items")
    suspend fun deleteAllItems()
}