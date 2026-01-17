package com.example.crcketscorer.domain.repository

import com.example.crcketscorer.domain.model.SampleModel
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface in the domain layer.
 * This defines the contract for data operations without implementation details.
 */
interface SampleRepository {
    /**
     * Get all items as a flow.
     */
    fun getAllItems(): Flow<List<SampleModel>>

    /**
     * Get a specific item by ID.
     */
    fun getItemById(id: String): Flow<SampleModel?>

    /**
     * Add a new item.
     */
    suspend fun addItem(item: SampleModel)

    /**
     * Update an existing item.
     */
    suspend fun updateItem(item: SampleModel)

    /**
     * Delete an item.
     */
    suspend fun deleteItem(id: String)

    /**
     * Delete all items.
     */
    suspend fun deleteAllItems()
}