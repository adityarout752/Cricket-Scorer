package com.example.crcketscorer.domain.usecase

import com.example.crcketscorer.domain.model.SampleModel
import com.example.crcketscorer.domain.repository.SampleRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for getting all items.
 * Use cases encapsulate business logic and are the entry point for the domain layer.
 */
class GetAllItemsUseCase @Inject constructor(
    private val repository: SampleRepository
) {
    operator fun invoke(): Flow<List<SampleModel>> {
        return repository.getAllItems()
    }
}