package com.example.crcketscorer.presentation.features.sample

import com.example.crcketscorer.presentation.base.MviEffect

/**
 * Effects for the Sample feature.
 * Effects represent one-time events like navigation, toasts, or dialogs.
 */
sealed class SampleEffect : MviEffect {
    /**
     * Show a toast message.
     */
    data class ShowToast(val message: String) : SampleEffect()

    /**
     * Show a snackbar message.
     */
    data class ShowSnackbar(val message: String) : SampleEffect()

    /**
     * Navigate to details screen.
     */
    data class NavigateToDetails(val itemId: String) : SampleEffect()

    /**
     * Navigate back.
     */
    data object NavigateBack : SampleEffect()
}