package com.fang.linkvault.data.models.Register

import com.fang.linkvault.data.models.Bookmark.User

data class RegisterResponse(
    val message:String,
    val token:String,
    val user: User,
)
