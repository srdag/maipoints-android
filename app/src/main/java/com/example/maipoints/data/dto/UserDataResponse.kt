package com.example.maipoints.data.dto

import com.google.gson.annotations.SerializedName


data class UserDataResponse(
    val email: String,
    @SerializedName("full_name") val fullName: String,
    val roles: List<String>
)
