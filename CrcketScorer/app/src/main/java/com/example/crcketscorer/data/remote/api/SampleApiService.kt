package com.example.crcketscorer.data.remote.api

import com.example.crcketscorer.data.remote.dto.SampleDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Retrofit API service for sample operations.
 * Defines the endpoints for the REST API.
 */
interface SampleApiService {

    /**
     * Get all items from the API.
     */
    @GET("items")
    suspend fun getAllItems(): Response<List<SampleDto>>

    /**
     * Get a specific item by ID.
     */
    @GET("items/{id}")
    suspend fun getItemById(@Path("id") id: String): Response<SampleDto>

    /**
     * Create a new item.
     */
    @POST("items")
    suspend fun createItem(@Body item: SampleDto): Response<SampleDto>

    /**
     * Update an existing item.
     */
    @PUT("items/{id}")
    suspend fun updateItem(
        @Path("id") id: String,
        @Body item: SampleDto
    ): Response<SampleDto>

    /**
     * Delete an item.
     */
    @DELETE("items/{id}")
    suspend fun deleteItem(@Path("id") id: String): Response<Unit>
}