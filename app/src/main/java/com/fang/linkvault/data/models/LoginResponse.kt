package com.fang.linkvault.data.models

data class LoginResponse(
    val message: String,
    val token: String,
    val user: User
)