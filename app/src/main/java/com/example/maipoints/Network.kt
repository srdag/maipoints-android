package com.example.maipoints

import android.util.Log
import com.google.gson.annotations.SerializedName
import okio.IOException
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

data class UserDataResponse(
    val email: String,
    @SerializedName("full_name") val fullName: String,
    val roles: List<String>
)

data class LoginBody(
    val email: String,
    val password: String,
)

data class LoginResponseBody(
    val token: String,
    @SerializedName("expires_at") val expiresAt: String,
    @SerializedName("onboarding_required") val onboardingRequired: Boolean,
)


interface ApiService {

    @POST("api/v1/auth/login")
    suspend fun login(@Body body: LoginBody): Response<LoginResponseBody>

    @GET("api/v1/me")
    suspend fun getUserData(@Header("Authorization") token: String): Response<UserDataResponse>

}

sealed interface LoginResult {
    data class Success(val token: String): LoginResult
    data class Error(val code: Int): LoginResult
    data class IOError(val message: String): LoginResult

}

// ivanova.as@student.mai.demo
// 48551f405991d27f01b63787b055ea66fe90e5e699b536d1364c7a2c2b4d6490
object MyApi {
    private val retrofit = Retrofit.Builder()
        .baseUrl("http://127.0.0.1:8081/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = retrofit.create<ApiService>()

    private suspend fun getUserData(token: String) {
        try {
            val response = apiService.getUserData("Bearer $token")
            if (response.isSuccessful) {
                val body = response.body()
                Log.d("EMAIL", "email: ${body?.email}")
                Log.d("FULL NAME", "full name: ${body?.fullName}")
                Log.d("ROLES", "roles: ${body?.roles?.joinToString(" ")}")
            }
        } catch (e: IOException) {
            Log.e("NETWORK_EXCEPTION", "ошибка сети", e)
        }

    }

    suspend fun login(email: String, password: String): LoginResult {
        try {
            val response = apiService.login(LoginBody(email, password))
            if (response.isSuccessful) {
                val token = response.body()?.token
                    ?: return LoginResult.IOError("Сервер не вернул токен")
                getUserData(token)
                return LoginResult.Success(token)
            } else {
                return LoginResult.Error(response.code())
            }
        } catch (e: IOException) {
            return LoginResult.IOError(e.message ?: "интернет ошибка")
        }

    }
}

