package com.example.plaintext.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.plaintext.R
import com.example.plaintext.ui.viewmodel.PreferencesViewModel

@Composable
fun Login_screen(
    navigateToList: () -> Unit,
    viewModel: PreferencesViewModel = hiltViewModel()
) {
    val preferences = viewModel.preferencesState
    var login by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showError by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(preferences.login, preferences.preencher) {
        if (preferences.preencher && login.isBlank()) login = preferences.login
    }

    Scaffold(topBar = { TopBarComponent() }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {

            // Cabeçalho com logo e frase de efeito, igual ao design original dos slides
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.secondary)
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Logo",
                    modifier = Modifier.width(64.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "\"The most secure password manager\"\nBob and Alice",
                    color = MaterialTheme.colorScheme.onSecondary,
                    fontStyle = FontStyle.Italic
                )
            }

            Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
                Text("Digite suas credenciais para continuar")

                Spacer(modifier = Modifier.height(20.dp))

                Text("Login:")
                OutlinedTextField(
                    value = login,
                    onValueChange = { login = it; showError = false },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("Senha:")
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it; showError = false },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                )

                if (showError) {
                    Text(
                        "Login ou senha inválidos",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = preferences.preencher,
                        onCheckedChange = { viewModel.updatePreencher(it) }
                    )
                    Text("Salvar as informações de login")
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    Button(
                        onClick = {
                            if (viewModel.checkCredentials(login, password)) navigateToList()
                            else showError = true
                        },
                        enabled = login.isNotBlank() && password.isNotBlank()
                    ) { Text("Enviar") }
                }
            }
        }
    }
}

@Composable
fun MyAlertDialog(shouldShowDialog: MutableState<Boolean>) {
    if (shouldShowDialog.value) {
        AlertDialog(
            onDismissRequest = { shouldShowDialog.value = false },
            title = { Text("Sobre") },
            text = { Text("PlainText Password Manager v1.0") },
            confirmButton = { Button(onClick = { shouldShowDialog.value = false }) { Text("OK") } }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent(navigateToSettings: (() -> Unit)? = null) {
    var expanded by remember { mutableStateOf(false) }
    val shouldShowDialog = remember { mutableStateOf(false) }
    MyAlertDialog(shouldShowDialog)

    TopAppBar(
        title = { Text("PlainText") },
        actions = {
            // O menu agora aparece em todas as telas que usam TopBarComponent
            // (antes só aparecia quando navigateToSettings era passado, então
            // sumia na tela de Login)
            IconButton(onClick = { expanded = true }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Abrir menu")
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                if (navigateToSettings != null) {
                    DropdownMenuItem(
                        text = { Text("Configurações") },
                        onClick = { expanded = false; navigateToSettings() }
                    )
                }
                DropdownMenuItem(
                    text = { Text("Sobre") },
                    onClick = { expanded = false; shouldShowDialog.value = true }
                )
            }
        }
    )
}