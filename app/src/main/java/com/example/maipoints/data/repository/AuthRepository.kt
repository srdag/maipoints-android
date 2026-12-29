package com.example.maipoints.data.repository

import com.example.maipoints.data.dto.LoginResult

interface AuthRepository {
    suspend fun login(email: String, password: String): LoginResult
}
