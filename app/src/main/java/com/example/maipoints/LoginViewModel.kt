package com.example.maipoints

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maipoints.data.dto.LoginResult
import com.example.maipoints.data.network.RetrofitClient
import com.example.maipoints.data.repository.AuthRepository
import com.example.maipoints.data.repository.AuthRepositoryImpl
import com.example.maipoints.domain.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUIState(
    val isLoading: Boolean = false,
    val message: String? = null,
    val isSuccess: Boolean = false,
    val user: User? = null
)

class LoginViewModel(
    private val authRepository: AuthRepository = AuthRepositoryImpl(RetrofitClient.apiService)
): ViewModel() {

    private val _loginUIState = MutableStateFlow(LoginUIState())
    val loginUIState: StateFlow<LoginUIState> = _loginUIState


    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginUIState.update {
                it.copy(
                    isLoading = true,
                    message = null,
                    isSuccess = false,
                    user = null
                )
            }

            try {
                when (val result = authRepository.login(email, password)) {

                    is LoginResult.Success -> {
                        _loginUIState.update {
                            it.copy(
                                user = result.user,
                                isSuccess = true,
                                message = "Успех"
                            )
                        }
                    }

                    is LoginResult.Error -> {
                        val message = when (result.code) {
                            401 -> "Неверная почта или пароль"
                            403 -> "Аккаунт отключён"
                            422 -> "Некорректные данные"
                            429 -> "Слишком много попыток"
                            in 500..599 -> "Ошибка сервера"
                            else -> "Не удалось войти"
                        }

                        _loginUIState.update {
                            it.copy(message = message)
                        }
                    }

                    is LoginResult.IOError -> {
                        _loginUIState.update {
                            it.copy(message = result.message)
                        }
                    }
                }
            } finally {
                _loginUIState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }

}