package com.example.crcketscorer.presentation.features.sample

import com.example.crcketscorer.presentation.base.MviIntent

/**
 * Intents for the Sample feature.
 * Intents represent user actions or events.
 */
sealed class SampleIntent : MviIntent {
    /**
     * Load all items.
     */
    data object LoadItems : SampleIntent()

    /**
     * Add a new item.
     */
    data class AddItem(
        val title: String,
        val description: String
    ) : SampleIntent()

    /**
     * Delete an item.
     */
    data class DeleteItem(val id: String) : SampleIntent()

    /**
     * Clear error message.
     */
    data object ClearError : SampleIntent()

    /**
     * Refresh items.
     */
    data object Refresh : SampleIntent()
}