package com.pjasoft.recipeapp.ui.Screens.Auth

import com.pjasoft.recipeapp.ui.Screens.MainScreenRoute
import com.pjasoft.recipeapp.ui.Screens.RegisterScreenRoute
import com.pjasoft.recipeapp.ui.viewModels.AuthViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.pjasoft.recipeapp.ui.Screens.HomeScreenRoute
import kotlin.reflect.KClass

@Composable
fun RegisterScreen(navController: NavController){
    val colors = MaterialTheme.colorScheme
    val viewModel : AuthViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: KClass<T>, extras: CreationExtras): T {
                return AuthViewModel() as T
            }
        }
    )

    var name by remember {
        mutableStateOf("")
    }

    var email by remember{
        mutableStateOf("")
    }

    var password by remember{
        mutableStateOf("")
    }

    var confirmPassword by remember{
        mutableStateOf("")
    }

    var isLoading by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ){
        Column(
            modifier = Modifier.fillMaxSize()
        )
        {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
                    .background(colors.primary),
            )
            Spacer(
                modifier = Modifier.weight(2f)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .height(550.dp)
                .padding(horizontal = 24.dp)
                .shadow(10.dp,RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background(colors.surface)
                .padding(vertical = 10.dp, horizontal = 10.dp),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Text(
                text = "Crear cuenta"
            )
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = name,
                shape = CircleShape,
                onValueChange = { name = it },
                singleLine = true,
                placeholder = {
                    Text(
                        text = "Nombre"
                    )
                }
            )
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = email,
                shape = CircleShape,
                onValueChange = { email = it },
                singleLine = true,
                placeholder = {
                    Text(
                        text = "Correo Electronico"
                    )
                }
            )
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = password,
                shape = CircleShape,
                onValueChange = { password = it },
                singleLine = true,
                placeholder = {
                    Text(
                        text = "Contraseña"
                    )
                },
                visualTransformation = PasswordVisualTransformation()
            )
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = confirmPassword,
                shape = CircleShape,
                onValueChange = { confirmPassword = it },
                singleLine = true,
                placeholder = {
                    Text(
                        text = "Confirmar contraseña"
                    )
                },
                visualTransformation = PasswordVisualTransformation()
            )
            Button(
                onClick = {
                    println("🔵 Botón Registrarse presionado")
                    println("📝 Datos: name=$name, email=$email")

                    // Validaciones
                    when {
                        name.isBlank() || email.isBlank() ||
                                password.isBlank() || confirmPassword.isBlank() -> {
                            println("Campos vacíos")
                        }
                        password != confirmPassword -> {
                            println("Contraseñas no coinciden")
                        }
                        password.length < 6 -> {
                            println("Contraseña mdebe de ser mayor a 5 caracteres")
                        }
                        else -> {
                            isLoading = true

                            viewModel.register(
                                name = name,
                                email = email,
                                password = password
                            ) { result, message ->
                                isLoading = false
                                println("Respuesta del servidor: result=$result, message=$message")

                                if (result) {
                                    println("Registro exitoso")
                                    navController.navigate(HomeScreenRoute) {
                                        popUpTo(RegisterScreenRoute) {
                                            inclusive = true
                                        }
                                    }
                                } else {
                                    println("Error en registro: $message")
                                }
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = colors.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Registrarse")
                }
            }
        }
    }
}