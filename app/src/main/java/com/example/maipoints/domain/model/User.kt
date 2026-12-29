package com.example.maipoints.domain.model

import com.example.maipoints.data.dto.UserDataResponse

data class User(
    val fullName: String,
    val email: String,
    val roles: List<String>,
)


