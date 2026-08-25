package com.example.plaintext.ui.screens.editList

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.plaintext.data.model.PasswordInfo
import com.example.plaintext.ui.screens.Screen
import com.example.plaintext.ui.screens.login.TopBarComponent

@Composable
fun EditList(
    args: Screen.EditList,
    navigateBack: () -> Unit,
    savePassword: (PasswordInfo) -> Unit,
    deletePassword: (PasswordInfo) -> Unit
) {
    val original = args.password
    var name by rememberSaveable { mutableStateOf(original.name) }
    var login by rememberSaveable { mutableStateOf(original.login) }
    var password by rememberSaveable { mutableStateOf(original.password) }
    var notes by rememberSaveable { mutableStateOf(original.notes) }
    var showDeleteConfirmation by rememberSaveable { mutableStateOf(false) }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmation = false },
            title = { Text("Excluir senha?") },
            text = { Text("A senha de ${original.name} será excluída permanentemente.") },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirmation = false }) { Text("Cancelar") }
            },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteConfirmation = false
                    deletePassword(original)
                    navigateBack()
                }) { Text("Excluir") }
            }
        )
    }

    Scaffold(topBar = { TopBarComponent() }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {

            // Faixa colorida com o título da tela, igual ao design original dos slides
            Text(
                text = if (original.id == 0) "Nova senha" else "Editar senha",
                color = MaterialTheme.colorScheme.onSecondary,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.secondary)
                    .padding(20.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(name, { name = it }, label = { Text("Nome") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(login, { login = it }, label = { Text("Usuário") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    password, { password = it }, label = { Text("Senha") },
                    visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    notes, { notes = it }, label = { Text("Notas") }, minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        savePassword(PasswordInfo(original.id, name.trim(), login.trim(), password, notes.trim()))
                        navigateBack()
                    },
                    enabled = name.isNotBlank() && login.isNotBlank() && password.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Salvar") }

                OutlinedButton(onClick = navigateBack, modifier = Modifier.fillMaxWidth()) { Text("Cancelar") }

                if (original.id != 0) {
                    TextButton(
                        onClick = { showDeleteConfirmation = true },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Excluir senha") }
                }
            }
        }
    }
}