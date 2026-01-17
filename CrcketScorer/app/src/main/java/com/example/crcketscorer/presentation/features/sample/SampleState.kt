package com.example.crcketscorer.presentation.features.sample

import com.example.crcketscorer.domain.model.SampleModel
import com.example.crcketscorer.presentation.base.MviState

/**
 * State for the Sample feature.
 * State represents the immutable data that the UI renders.
 */
data class SampleState(
    val items: List<SampleModel> = emptyList(),
    val isLoading: Boolean = false,
    val isAdding: Boolean = false,
    val isDeleting: Boolean = false,
    val error: String? = null,
    val isRefreshing: Boolean = false
) : MviState