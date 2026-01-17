package com.example.crcketscorer.data.repository

import com.example.crcketscorer.data.local.SampleDao
import com.example.crcketscorer.data.mapper.SampleMapper
import com.example.crcketscorer.domain.model.SampleModel
import com.example.crcketscorer.domain.repository.SampleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of the SampleRepository interface.
 * This class is in the data layer and implements the domain repository contract.
 */
class SampleRepositoryImpl @Inject constructor(
    private val sampleDao: SampleDao
) : SampleRepository {

    override fun getAllItems(): Flow<List<SampleModel>> {
        return sampleDao.getAllItems().map { entities ->
            SampleMapper.toDomainModelList(entities)
        }
    }

    override fun getItemById(id: String): Flow<SampleModel?> {
        return sampleDao.getItemById(id).map { entity ->
            entity?.let { SampleMapper.toDomainModel(it) }
        }
    }

    override suspend fun addItem(item: SampleModel) {
        val entity = SampleMapper.toEntity(item)
        sampleDao.insertItem(entity)
    }

    override suspend fun updateItem(item: SampleModel) {
        val entity = SampleMapper.toEntity(item)
        sampleDao.updateItem(entity)
    }

    override suspend fun deleteItem(id: String) {
        sampleDao.deleteItem(id)
    }

    override suspend fun deleteAllItems() {
        sampleDao.deleteAllItems()
    }
}