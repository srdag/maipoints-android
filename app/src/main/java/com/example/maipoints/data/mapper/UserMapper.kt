package com.example.maipoints.data.mapper

import com.example.maipoints.data.dto.UserDataResponse
import com.example.maipoints.domain.model.User

fun UserDataResponse.toUser(): User = User(
    fullName = this.fullName,
    email = this.email,
    roles = this.roles
)
