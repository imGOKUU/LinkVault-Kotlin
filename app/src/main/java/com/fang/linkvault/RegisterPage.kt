package com.fang.linkvault

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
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
    val registerSuccess = remember{mutableStateOf("")}
val authResponse = viewModel.authResponse.collectAsStateWithLifecycle()
    val isRegistered = remember { mutableStateOf(true) }

    LaunchedEffect(authResponse.value){
        if(authResponse.value==true){
            registerSuccess.value="Register Success"
        }else{
            registerSuccess.value="Register Failed"
        }
    }

    Box (modifier = Modifier
        .fillMaxSize()
        .padding(all = 22.dp)
        .padding(all = 32.dp),
        contentAlignment = Alignment.Center
        ){
        Column(modifier=Modifier.fillMaxWidth()){
            if (isRegistered.value == true) {
                registerUi(viewModel, name, email, password, registerSuccess)
            } else {
                loginUi(viewModel, email, password)
            }
            Spacer(modifier = Modifier.height(32.dp))
            Box(modifier= Modifier
                .clip(shape = RoundedCornerShape(12.dp))
                .background(color = Color.Gray)
                .padding(12.dp).align(Alignment.CenterHorizontally)
                .clickable(onClick = { isRegistered.value = !isRegistered.value })) {
                Text(if(isRegistered.value==true) "Already a user?" else "New User?",)
            }
        }

    }
}

@Composable
fun registerUi(viewModel: AuthViewModel,name: MutableState<String>,email: MutableState<String>,password: MutableState<String>,registerSuccess: MutableState<String>){
    Card(modifier = Modifier
        .fillMaxWidth()
        .shadow(12.dp)
        .background(color = Color.White, shape = RoundedCornerShape(12.dp))) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 12.dp)
                .padding(all = 22.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = name.value,
                onValueChange = { name.value = it },
                label = { Text("Name") }
            )
            OutlinedTextField(
                value = email.value,
                onValueChange = { email.value = it },
                label = { Text("Email") }
            )
            OutlinedTextField(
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
                enabled = name.value.isNotEmpty() && password.value.isNotEmpty() && email.value.isNotEmpty(),
            ) {
                Text("Register")
            }
            Text(
                "${registerSuccess.value}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color.Red
            )


        }

    }
}
@Composable
fun loginUi(viewModel: AuthViewModel,email: MutableState<String>,password: MutableState<String>){
    Card(modifier = Modifier
        .fillMaxWidth()
        .shadow(12.dp)
        .background(color = Color.White, shape = RoundedCornerShape(12.dp))) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 12.dp)
                .padding(all = 22.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = email.value,
                onValueChange = { email.value = it },
                label = { Text("Email") }
            )
            OutlinedTextField(
                value = password.value,
                onValueChange = { password.value = it },
                label = { Text("Password") }
            )

            TextButton(

                onClick =
                    {
                       viewModel.loginuser(
                            email.value,
                           password.value,
                        )

                    },
                enabled = password.value.isNotEmpty() && email.value.isNotEmpty(),
            ) {
                Text("Login")
            }



        }

    }
}