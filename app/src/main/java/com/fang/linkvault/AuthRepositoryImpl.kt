package com.fang.linkvault

import androidx.compose.lint.Name
import com.fang.linkvault.data.models.RegisterRequest
import com.fang.linkvault.data.service.AuthService
import javax.inject.Inject

internal class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
) : AuthRepository{
    override  suspend fun register(
        name: String,
        email:String,
        password:String,
    ){
        authService.register(
            RegisterRequest(
                name,
                email,
                password
            )
        )
    }
}