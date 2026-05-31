package com.fang.linkvault.data.models

data class RegisterResponse(
val message:String,
    val token:String,
    val user:User,
)
data class User(
    val id:String,
    val name:String,
    val email:String,
   val avatar :String,
)
