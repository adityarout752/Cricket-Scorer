package com.example.crcketscorer.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object for API responses.
 * DTOs are used to map JSON responses from the API.
 */
data class SampleDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("timestamp")
    val timestamp: Long
)