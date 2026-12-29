package com.example.maipoints.data.network

import com.example.maipoints.data.dto.LoginBody
import com.example.maipoints.data.dto.LoginResponseBody
import com.example.maipoints.data.dto.UserDataResponse
import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface ApiService {

    @POST("api/v1/auth/login")
    suspend fun login(@Body body: LoginBody): Response<LoginResponseBody>

    @GET("api/v1/me")
    suspend fun getUserData(@Header("Authorization") token: String): Response<UserDataResponse>

}