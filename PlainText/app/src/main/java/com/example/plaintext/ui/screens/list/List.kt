package com.example.plaintext.ui.screens.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.plaintext.ui.screens.login.TopBarComponent

// TODO: modelo e dados temporários, só para construir a UI. Serão
// substituídos por Password/PasswordInfo (Room) no commit
// "6 - Banco de dados das Senhas".
data class FakePasswordInfo(val id: Int, val name: String, val login: String)

private fun fakePasswords() = listOf(
    FakePasswordInfo(1, "Gmail", "natalia@gmail.com"),
    FakePasswordInfo(2, "GitHub", "natalia.dev"),
    FakePasswordInfo(3, "Netflix", "natalia@gmail.com"),
)

@Composable
fun ListView() {
    val passwords = remember { fakePasswords() }
    Scaffold(topBar = { TopBarComponent() }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(passwords, key = { it.id }) { password ->
                PasswordListItem(password)
            }
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) { Text("Carregando...") }
}

@Composable
private fun PasswordListItem(password: FakePasswordInfo) {
    Column(
        modifier = Modifier.fillMaxWidth().clickable { }.padding(16.dp)
    ) {
        Text(password.name, style = MaterialTheme.typography.titleMedium)
        Text(password.login, style = MaterialTheme.typography.bodyMedium)
    }
}