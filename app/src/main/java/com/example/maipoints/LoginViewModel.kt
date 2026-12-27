package com.example.maipoints

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUIState(
    val isLoading: Boolean = false,
    val message: String? = null,
    val isSuccess: Boolean = false,
)

class LoginViewModel: ViewModel() {

    private val _loginUIState = MutableStateFlow(LoginUIState())
    val loginUIState: StateFlow<LoginUIState> = _loginUIState


    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginUIState.update {
                it.copy(
                    message = "",
                    isLoading = true,
                    isSuccess = false,
                )
            }
            try {
                when (val result = MyApi.login(email, password)) {
                    is LoginResult.Error -> {
                        val message = when (result.code) {
                            401 -> "Неверная почта или пароль"
                            403 -> "Аккаунт отключён. Обратитесь к администратору"
                            422 -> "Проверьте правильность введённых данных"
                            429 -> "Слишком много попыток входа. Попробуйте позже"
                            in 500..599 -> "Ошибка сервера. Попробуйте позже"
                            else -> "Не удалось войти. Код ошибки: ${result.code}"
                        }
                        _loginUIState.update { it.copy(message = message, isSuccess = false) }
                    }
                    is LoginResult.Success -> {
                        _loginUIState.update { it.copy(message = "Успех", isSuccess = true) }
                    }
                    is LoginResult.IOError -> {
                        _loginUIState.update { it.copy(message = result.message, isSuccess = false) }
                    }
                }
            }
            finally {
                _loginUIState.update { it.copy(isLoading = false) }
            }

        }
    }

}