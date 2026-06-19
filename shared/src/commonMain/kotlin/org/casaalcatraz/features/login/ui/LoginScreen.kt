package org.casaalcatraz.features.login.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController // Para el teclado
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import casaalcatraz.shared.generated.resources.Res
import casaalcatraz.shared.generated.resources.logo
import org.casaalcatraz.features.login.domain.model.LoginModel
import org.casaalcatraz.features.login.presentation.LoginUiState
import org.casaalcatraz.features.login.presentation.LoginViewModel
import org.jetbrains.compose.resources.painterResource

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: (LoginModel) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var userIdInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    // ⌨️ Controlador para ocultar el teclado
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = "Logo del Hotel",
            modifier = Modifier
                .size(140.dp) // Tamaño adecuado para el login
                .padding(bottom = 32.dp)
        )
        // 1. Campo de texto para el ID / Usuario
        OutlinedTextField(
            value = userIdInput,
            onValueChange = { userIdInput = it },
            label = { Text("Ingresa tu ID o Usuario") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 2. 🔑 NUEVO: Campo de texto para la Contraseña
        OutlinedTextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth(),
            // Oculta el texto si isPasswordVisible es falso
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done // Cambia el botón del teclado a "Hecho"
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    // Si presionan "Hecho" en el teclado físico/pantalla, también loguea y oculta
                    keyboardController?.hide()
                    viewModel.onLoginClick(
                        userIdInput, passwordInput
                    ) // O el parámetro que use tu ViewModel
                }
            ),
            // Ícono de ojo para alternar visibilidad
            trailingIcon = {
                TextButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Text(if (isPasswordVisible) "Ocultar" else "Ver")
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 3. Botón de Login
        Button(
            onClick = {
                // 🛑 Oculta el teclado inmediatamente al hacer clic
                keyboardController?.hide()
                viewModel.onLoginClick(userIdInput, passwordInput)
            },
            enabled = uiState !is LoginUiState.Loading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 4. Reacción a estados
        when (val state = uiState) {
            is LoginUiState.Loading -> CircularProgressIndicator()
            is LoginUiState.Error -> Text(
                "Error: ${state.message}",
                color = MaterialTheme.colorScheme.error
            )

            is LoginUiState.Success -> {
                LaunchedEffect(state.user) {
                    onLoginSuccess(state.user)
                }
            }

            LoginUiState.Idle -> { /* Nada */
            }
        }
    }
}

