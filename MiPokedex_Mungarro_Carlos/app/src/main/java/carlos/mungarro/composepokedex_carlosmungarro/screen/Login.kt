package carlos.mungarro.composepokedex_carlosmungarro.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import carlos.mungarro.composepokedex_carlosmungarro.R
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.ElectricYellow
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Red
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.White

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToRegister: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ElectricYellow)
            .padding(24.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(40.dp))

            Image(
                painter = painterResource(R.drawable.poke_ball),
                contentDescription = "logo",
                modifier = Modifier.size(150.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Pokedex",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Red
            )

            Spacer(Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(24.dp)
                ) {

                    Text(
                        text = "Iniciar sesión",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            error = ""
                        },
                        label = { Text("Correo electrónico") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            error = ""
                        },
                        label = { Text("Contraseña") },
                        singleLine = true,
                        visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    if (error.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = error,
                            color = Red,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    Button(
                        onClick = {

                            when {

                                email.isBlank() ->
                                    error = "Ingrese su correo"

                                !isValidEmail(email) ->
                                    error = "Correo no válido"

                                password.isBlank() ->
                                    error = "Ingrese su contraseña"

                                password.length < 6 ->
                                    error = "La contraseña debe tener mínimo 6 caracteres"

                                else ->
                                    onLoginSuccess()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Red)
                    ) {

                        Text(
                            "Ingresar",
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    TextButton(
                        onClick = onGoToRegister,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            "Crear cuenta",
                            color = Red
                        )
                    }
                }
            }
        }
    }
}