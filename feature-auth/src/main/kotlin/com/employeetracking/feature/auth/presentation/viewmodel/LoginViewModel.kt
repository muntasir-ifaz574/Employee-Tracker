package com.employeetracking.feature.auth.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import com.employeetracking.core.base.BaseViewModel
import com.employeetracking.domain.usecases.auth.LoginUseCase
import com.employeetracking.domain.entities.EmployeeEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<LoginUiState, LoginUiEvent>() {
    
    private val _uiState = MutableStateFlow(LoginUiState())
    override val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    
    override fun createInitialState(): LoginUiState = LoginUiState()
    
    override suspend fun handleEventInternal(event: LoginUiEvent) {
        when (event) {
            is LoginUiEvent.Login -> {
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                loginUseCase(LoginUseCase.LoginParams(event.email, event.password))
                    .collect { result ->
                        result.fold(
                            onSuccess = { employee ->
                                _uiState.value = _uiState.value.copy(
                                    isLoading = false,
                                    isLoginSuccessful = true,
                                    employee = employee
                                )
                            },
                            onFailure = { exception ->
                                _uiState.value = _uiState.value.copy(
                                    isLoading = false,
                                    error = exception.message
                                )
                            }
                        )
                    }
            }
            is LoginUiEvent.ClearError -> {
                _uiState.value = _uiState.value.copy(error = null)
            }
        }
    }
}

data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoginSuccessful: Boolean = false,
    val employee: EmployeeEntity? = null,
    val error: String? = null
)

sealed class LoginUiEvent {
    data class Login(val email: String, val password: String) : LoginUiEvent()
    object ClearError : LoginUiEvent()
}
