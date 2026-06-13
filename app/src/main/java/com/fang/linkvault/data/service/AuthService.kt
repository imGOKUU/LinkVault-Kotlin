package com.fang.linkvault.data.service

import com.fang.linkvault.LOGIN_API
import com.fang.linkvault.REGISTER_API
import com.fang.linkvault.data.models.LoginRequest
import com.fang.linkvault.data.models.LoginResponse
import com.fang.linkvault.data.models.RegisterRequest
import com.fang.linkvault.data.models.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
@POST(REGISTER_API)
suspend fun register(@Body req: RegisterRequest): Response<RegisterResponse>
@POST(LOGIN_API)
suspend fun login(@Body req: LoginRequest): Response<LoginResponse>
}