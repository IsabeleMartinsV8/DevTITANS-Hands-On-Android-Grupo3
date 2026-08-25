package com.example.plaintext.ui.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

// TODO: por enquanto a validação é local (hardcoded). O ViewModel de
// autenticação entra no próximo commit (2.2 - LoginScreenViewModel).
private const val HARDCODED_LOGIN = "devtitans"
private const val HARDCODED_PASSWORD = "123"

@Composable
fun Login_screen() {
    var login by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showError by rememberSaveable { mutableStateOf(false) }

    Scaffold(topBar = { TopBarComponent() }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Gerenciador de senhas PlainText")
            OutlinedTextField(
                value = login,
                onValueChange = { login = it; showError = false },
                label = { Text("Login") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; showError = false },
                label = { Text("Senha") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            )
            if (showError) Text("Login ou senha inválidos", modifier = Modifier.padding(top = 8.dp))
            Button(
                onClick = {
                    showError = !(login == HARDCODED_LOGIN && password == HARDCODED_PASSWORD)
                },
                enabled = login.isNotBlank() && password.isNotBlank(),
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp)
            ) { Text("Entrar") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent() {
    TopAppBar(title = { Text("PlainText") })
}