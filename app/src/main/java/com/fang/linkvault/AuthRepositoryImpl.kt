package com.fang.linkvault

import com.fang.linkvault.data.models.Login.LoginRequest
import com.fang.linkvault.data.models.Register.RegisterRequest
import com.fang.linkvault.data.service.AuthService
import com.fang.linkvault.data.service.TokenManager
import java.lang.Exception
import javax.inject.Inject

internal class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
    private val tokenManager: TokenManager
) : AuthRepository{
    override  suspend fun register(
        name: String,
        email:String,
        password:String,
        onSuccess:()->Unit,
        onError: ()->Unit
    ){
        try{
     val response= authService.register(
                RegisterRequest(
                    name,
                    email,
                    password
                )
            )
if(response.isSuccessful){
    val body = response.body()
    println("${body?.message}")
    onSuccess()
}else{
    println("Error registering user : ${response.code()}")
    onError()
}
        }
        catch (e: Exception){
            println("failed register : ${e.message}")
        }
    }

    override suspend fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
try {
    val response = authService.login(LoginRequest(email, password))
    if(response.isSuccessful){
        val body = response.body()
        println("${body?.message}")
        if(body?.token != null){
            tokenManager.saveToken(body.token)
        }else{
            println("No token found")
        }
        onSuccess()
    }else{
        println("Error logging in : ${response.code()}")
        onError()
    }
}catch (e: Exception){

}
    }


}
