package com.example.crcketscorer.domain.usecase

import com.example.crcketscorer.core.util.Result
import com.example.crcketscorer.domain.model.SampleModel
import com.example.crcketscorer.domain.repository.SampleRepository
import javax.inject.Inject

/**
 * Use case for adding a new item.
 */
class AddItemUseCase @Inject constructor(
    private val repository: SampleRepository
) {
    suspend operator fun invoke(title: String, description: String): Result<SampleModel> {
        // Business logic validation
        if (title.isBlank()) {
            return Result.Error(IllegalArgumentException("Title cannot be empty"))
        }

        if (description.isBlank()) {
            return Result.Error(IllegalArgumentException("Description cannot be empty"))
        }

        return try {
            val item = SampleModel(
                id = generateId(),
                title = title.trim(),
                description = description.trim(),
                timestamp = System.currentTimeMillis()
            )
            repository.addItem(item)
            Result.Success(item)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    private fun generateId(): String {
        return java.util.UUID.randomUUID().toString()
    }
}