package com.example.ksafekmp

import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val email: String = "",
    val password: String = ""
)