package com.example.crcketscorer.presentation.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * Base MVI ViewModel that provides common functionality for all ViewModels.
 *
 * @param I The type of Intent
 * @param S The type of State
 * @param E The type of Effect
 */
abstract class MviViewModel<I : MviIntent, S : MviState, E : MviEffect>(
    initialState: S
) : ViewModel() {

    /**
     * The current state of the ViewModel.
     * Exposed as a StateFlow for UI observation.
     */
    private val _state: MutableStateFlow<S> = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state.asStateFlow()

    /**
     * Channel for emitting one-time effects.
     * Effects are consumed by the UI and not replayed.
     */
    private val _effect: Channel<E> = Channel()
    val effect: Flow<E> = _effect.receiveAsFlow()

    /**
     * Intent flow that can be used to process intents.
     */
    private val _intent: MutableSharedFlow<I> = MutableSharedFlow()

    init {
        // Subscribe to intent flow and process each intent
        viewModelScope.launch {
            _intent.collect { intent ->
                handleIntent(intent)
            }
        }
    }

    /**
     * Process an intent and update state accordingly.
     * This is the main entry point for user actions.
     *
     * @param intent The intent to process
     */
    fun onIntent(intent: I) {
        viewModelScope.launch {
            _intent.emit(intent)
        }
    }

    /**
     * Handle the intent and update state.
     * Subclasses must implement this method to define their intent handling logic.
     *
     * @param intent The intent to handle
     */
    protected abstract fun handleIntent(intent: I)

    /**
     * Update the state with a new value.
     *
     * @param reducer A function that takes the current state and returns the new state
     */
    protected fun updateState(reducer: (S) -> S) {
        _state.value = reducer(_state.value)
    }

    /**
     * Send a one-time effect to the UI.
     *
     * @param effect The effect to send
     */
    protected fun sendEffect(effect: E) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

    /**
     * Get the current state value.
     * Useful for synchronous access to state.
     */
    protected val currentState: S
        get() = _state.value
}