package com.fang.linkvault.data.models

data class RegisterResponse(
val message:String,
    val token:String,
    val user:User,
)
