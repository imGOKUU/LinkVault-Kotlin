package com.fang.linkvault

import androidx.compose.material3.Text
import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fang.linkvault.data.BookmarkRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val bookmarkRepository: BookmarkRepository
): ViewModel(){

    private val _authResponse = MutableStateFlow<Boolean>(false)
    val authResponse= _authResponse.asStateFlow()

     fun registerUser(
        name:String,
        email:String,
        password:String,
    ){
        viewModelScope.launch {
             authRepository.register(
                 name,
                 email,
                 password,
                 onSuccess = {
                     viewModelScope.launch { _authResponse.emit(true) }
                 },
                 onError = {
                     viewModelScope.launch{ _authResponse.emit(false) }
                 }
             )
         }
    }
    fun loginuser(
        email:String,
        password:String,
    ) {
        viewModelScope.launch {
            authRepository.login(
                email = email,
                password,
                onSuccess = {
                    println("User login successful")
                    createBookmark()
                    getBookmarks()
                },
                onError = {
                    println("User login failed")
                }
            )
        }
    }
    fun createBookmark(){
        viewModelScope.launch {
            bookmarkRepository.createBookmark(
                onSuccess = {
                    println("Bookmark created  successful")
                },
                onError = {
                    println("Bookmark created  failed")
                }
            )
        }
    }
        fun getBookmarks(
        ){
            viewModelScope.launch {
                bookmarkRepository.getBookmark(
                    onSuccess = {
                        println("User login successful")
                    },
                    onError = {
                        println("User login failed")
                    }
                )
            }
    }
}