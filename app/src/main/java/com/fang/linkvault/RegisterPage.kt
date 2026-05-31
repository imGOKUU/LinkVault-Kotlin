package com.fang.linkvault

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.room.util.TableInfo

@Composable
fun RegisterPage(
viewModel: AuthViewModel= hiltViewModel()
){
 val name = remember { mutableStateOf("") }
 val password = remember { mutableStateOf("") }
 val email = remember { mutableStateOf("") }


Column{
    TextField(
        value = name.value,
        onValueChange = {name.value=it},
        label = { Text("Name") }
    )
    TextField(
        value = email.value,
        onValueChange = { email.value = it },
        label = { Text("Email") }
    )
    TextField(
        value = password.value,
        onValueChange = { password.value = it },
        label = { Text("Password") }
    )

     TextButton(

         onClick =
             {
                 viewModel.registerUser(
                     name.value,
                     email.value,
                     password.value
                 )
             },
         enabled = name.value.isNotEmpty()&&password.value.isNotEmpty()&&email.value.isNotEmpty(),
     ){
         Text("Register")
 }
}
}