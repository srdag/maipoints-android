package com.example.maipoints.data.repository

import com.example.maipoints.data.dto.LoginBody
import com.example.maipoints.data.dto.LoginResult
import com.example.maipoints.data.network.ApiService
import com.example.maipoints.data.mapper.toUser
import okio.IOException

class AuthRepositoryImpl(
    private val apiService: ApiService
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): LoginResult {
        return try {
            val response = apiService.login(
                LoginBody(email, password)
            )

            if (!response.isSuccessful) {
                return LoginResult.Error(response.code())
            }

            val token = response.body()?.token
                ?: return LoginResult.IOError("Сервер не вернул токен")

            getUserData(token)

        } catch (e: IOException) {
            LoginResult.IOError("Ошибка сети")
        }
    }

    private suspend fun getUserData(token: String): LoginResult {
        val response = apiService.getUserData("Bearer $token")

        if (!response.isSuccessful) {
            return LoginResult.Error(response.code())
        }

        val body = response.body()
            ?: return LoginResult.IOError("Сервер не вернул пользователя")

        return LoginResult.Success(body.toUser())
    }
}