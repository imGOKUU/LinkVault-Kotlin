package com.fang.linkvault

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
): ViewModel(){
     fun registerUser(
        name:String,
        email:String,
        password:String,
    ){
        viewModelScope.launch {
             authRepository.register(
                 name,
                 email,
                 password
             )
         }
    }
}