package com.example.crcketscorer.data.remote

/**
 * A sealed class representing different network states.
 * Useful for handling API responses and errors.
 */
sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val message: String, val code: Int? = null) : NetworkResult<Nothing>()
    data object Loading : NetworkResult<Nothing>()
}