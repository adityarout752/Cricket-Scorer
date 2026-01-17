package com.example.crcketscorer.domain.usecase

import com.example.crcketscorer.core.util.Result
import com.example.crcketscorer.domain.repository.SampleRepository
import javax.inject.Inject

/**
 * Use case for deleting an item.
 */
class DeleteItemUseCase @Inject constructor(
    private val repository: SampleRepository
) {
    suspend operator fun invoke(id: String): Result<Unit> {
        if (id.isBlank()) {
            return Result.Error(IllegalArgumentException("ID cannot be empty"))
        }

        return try {
            repository.deleteItem(id)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}