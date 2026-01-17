package com.example.crcketscorer.presentation.features.sample

import androidx.lifecycle.viewModelScope
import com.example.crcketscorer.domain.model.SampleModel
import com.example.crcketscorer.domain.usecase.AddItemUseCase
import com.example.crcketscorer.domain.usecase.DeleteItemUseCase
import com.example.crcketscorer.domain.usecase.GetAllItemsUseCase
import com.example.crcketscorer.presentation.base.MviViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Sample feature.
 * Implements MVI pattern with Clean Architecture.
 */
@HiltViewModel
class SampleViewModel @Inject constructor(
    private val getAllItemsUseCase: GetAllItemsUseCase,
    private val addItemUseCase: AddItemUseCase,
    private val deleteItemUseCase: DeleteItemUseCase
) : MviViewModel<SampleIntent, SampleState, SampleEffect>(
    initialState = SampleState()
) {

    init {
        // Load items when ViewModel is created
        onIntent(SampleIntent.LoadItems)
    }

    override fun handleIntent(intent: SampleIntent) {
        when (intent) {
            is SampleIntent.LoadItems -> loadItems()
            is SampleIntent.AddItem -> addItem(intent.title, intent.description)
            is SampleIntent.DeleteItem -> deleteItem(intent.id)
            is SampleIntent.ClearError -> clearError()
            is SampleIntent.Refresh -> refreshItems()
        }
    }

    private fun loadItems() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null) }

            getAllItemsUseCase()
                .catch { exception ->
                    updateState {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Failed to load items"
                        )
                    }
                }
                .collect { items ->
                    updateState {
                        it.copy(
                            items = items,
                            isLoading = false
                        )
                    }
                }
        }
    }

    private fun addItem(title: String, description: String) {
        viewModelScope.launch {
            updateState { it.copy(isAdding = true, error = null) }

            addItemUseCase(title, description)
                .onSuccess { item ->
                    updateState {
                        it.copy(
                            isAdding = false,
                            items = it.items + item
                        )
                    }
                    sendEffect(SampleEffect.ShowSnackbar("Item added successfully"))
                }
                .onError { exception ->
                    updateState {
                        it.copy(
                            isAdding = false,
                            error = exception.message ?: "Failed to add item"
                        )
                    }
                    sendEffect(SampleEffect.ShowToast("Failed to add item"))
                }
        }
    }

    private fun deleteItem(id: String) {
        viewModelScope.launch {
            updateState { it.copy(isDeleting = true, error = null) }

            deleteItemUseCase(id)
                .onSuccess {
                    updateState {
                        it.copy(
                            isDeleting = false,
                            items = it.items.filter { it.id != id }
                        )
                    }
                    sendEffect(SampleEffect.ShowSnackbar("Item deleted successfully"))
                }
                .onError { exception ->
                    updateState {
                        it.copy(
                            isDeleting = false,
                            error = exception.message ?: "Failed to delete item"
                        )
                    }
                    sendEffect(SampleEffect.ShowToast("Failed to delete item"))
                }
        }
    }

    private fun clearError() {
        updateState { it.copy(error = null) }
    }

    private fun refreshItems() {
        viewModelScope.launch {
            updateState { it.copy(isRefreshing = true) }

            getAllItemsUseCase()
                .catch { exception ->
                    updateState {
                        it.copy(
                            isRefreshing = false,
                            error = exception.message ?: "Failed to refresh items"
                        )
                    }
                }
                .collect { items ->
                    updateState {
                        it.copy(
                            items = items,
                            isRefreshing = false
                        )
                    }
                }
        }
    }
}