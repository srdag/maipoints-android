package com.example.maipoints.data.dto

import com.example.maipoints.domain.model.User

sealed interface LoginResult {
    data class Success(val user: User): LoginResult
    data class Error(val code: Int): LoginResult
    data class IOError(val message: String): LoginResult

}