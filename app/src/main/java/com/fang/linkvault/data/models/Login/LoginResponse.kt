package com.fang.linkvault.data.models.Login

import com.fang.linkvault.data.models.Bookmark.User

data class LoginResponse(
    val message: String,
    val token: String,
    val user: User
)