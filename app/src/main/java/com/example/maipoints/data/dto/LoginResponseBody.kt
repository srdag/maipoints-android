package com.example.maipoints.data.dto

import com.google.gson.annotations.SerializedName

data class LoginResponseBody(
    val token: String,
    @SerializedName("expires_at") val expiresAt: String,
    @SerializedName("onboarding_required") val onboardingRequired: Boolean,
)
