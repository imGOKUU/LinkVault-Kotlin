package com.fang.linkvault.data.service

import com.fang.linkvault.LOGIN_API
import com.fang.linkvault.REGISTER_API
import com.fang.linkvault.data.models.Login.LoginRequest
import com.fang.linkvault.data.models.Login.LoginResponse
import com.fang.linkvault.data.models.Register.RegisterRequest
import com.fang.linkvault.data.models.Register.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
@POST(REGISTER_API)
suspend fun register(@Body req: RegisterRequest): Response<RegisterResponse>
@POST(LOGIN_API)
suspend fun login(@Body req: LoginRequest): Response<LoginResponse>
}