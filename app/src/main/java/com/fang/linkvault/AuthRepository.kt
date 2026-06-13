package com.fang.linkvault

interface AuthRepository {
    suspend fun register(
         name:String,
         email:String,
         password:String,
         onSuccess:()->Unit,
         onError: ()->Unit
    )
    suspend fun login(
        email:String,
        password:String,
        onSuccess:()->Unit,
        onError: ()->Unit
    )
}