package com.example.crcketscorer.data.mapper

import com.example.crcketscorer.data.local.entity.SampleEntity
import com.example.crcketscorer.domain.model.SampleModel

/**
 * Mapper for converting between domain models and data entities.
 * This separates the domain layer from the data layer.
 */
object SampleMapper {

    /**
     * Convert a domain model to a database entity.
     */
    fun toEntity(model: SampleModel): SampleEntity {
        return SampleEntity(
            id = model.id,
            title = model.title,
            description = model.description,
            timestamp = model.timestamp
        )
    }

    /**
     * Convert a database entity to a domain model.
     */
    fun toDomainModel(entity: SampleEntity): SampleModel {
        return SampleModel(
            id = entity.id,
            title = entity.title,
            description = entity.description,
            timestamp = entity.timestamp
        )
    }

    /**
     * Convert a list of entities to domain models.
     */
    fun toDomainModelList(entities: List<SampleEntity>): List<SampleModel> {
        return entities.map { toDomainModel(it) }
    }
}