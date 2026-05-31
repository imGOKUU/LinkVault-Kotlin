package com.fang.linkvault

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun RegisterPage(
viewModel: AuthViewModel= hiltViewModel()
){
 val name = remember { mutableStateOf("") }
 val password = remember { mutableStateOf("") }
 val email = remember { mutableStateOf("") }
    val registerSucces = remember{mutableStateOf("")}
val authresponse = viewModel.authResponse.collectAsStateWithLifecycle()

    LaunchedEffect(authresponse.value){
        if(authresponse.value==true){
            registerSucces.value="Register Success"
        }else{
            registerSucces.value="Register Failed"
        }
    }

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
    Text("${registerSucces.value}",
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        color = Color.Red)
}
}