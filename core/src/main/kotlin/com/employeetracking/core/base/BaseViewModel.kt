package com.employeetracking.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<UiState, UiEvent> : ViewModel() {
    
    private val _uiState = MutableStateFlow(createInitialState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    protected abstract fun createInitialState(): UiState
    
    protected fun updateState(update: UiState.() -> UiState) {
        _uiState.value = _uiState.value.update()
    }
    
    protected fun handleEvent(event: UiEvent) {
        viewModelScope.launch {
            try {
                handleEventInternal(event)
            } catch (e: Exception) {
                handleError(e)
            }
        }
    }
    
    protected abstract suspend fun handleEventInternal(event: UiEvent)
    
    protected open fun handleError(exception: Exception) {
        // Override in subclasses to handle specific errors
    }
}
