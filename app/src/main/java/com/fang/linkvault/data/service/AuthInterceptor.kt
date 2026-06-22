package com.fang.linkvault.data.service

import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
): Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking {
            tokenManager.getToken()
        }
        val request = chain.request().newBuilder().apply {
            token.let{
                addHeader("Authorization", "Bearer $it")
            }
        }
            .build()
        return chain.proceed(request)
    }

}