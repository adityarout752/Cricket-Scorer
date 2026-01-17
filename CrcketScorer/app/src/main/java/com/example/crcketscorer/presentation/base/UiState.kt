package com.example.crcketscorer.presentation.base

/**
 * A sealed class representing different UI states.
 * Useful for loading, success, and error states.
 */
sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

/**
 * Extension function to map UiState to a result.
 */
fun <T> UiState<T>.getOrNull(): T? = when (this) {
    is UiState.Success -> data
    else -> null
}

/**
 * Extension function to check if UiState is loading.
 */
fun <T> UiState<T>.isLoading(): Boolean = this is UiState.Loading

/**
 * Extension function to check if UiState is success.
 */
fun <T> UiState<T>.isSuccess(): Boolean = this is UiState.Success

/**
 * Extension function to check if UiState is error.
 */
fun <T> UiState<T>.isError(): Boolean = this is UiState.Error