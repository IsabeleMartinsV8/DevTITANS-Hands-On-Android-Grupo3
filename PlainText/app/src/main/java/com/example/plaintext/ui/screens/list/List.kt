package com.example.plaintext.ui.screens.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.plaintext.data.model.PasswordInfo
import com.example.plaintext.ui.screens.login.TopBarComponent
import com.example.plaintext.ui.viewmodel.ListViewModel

@Composable
fun ListView(
    navigateToSettings: () -> Unit,
    navigateToEdit: (PasswordInfo) -> Unit,
    viewModel: ListViewModel = hiltViewModel()
) {
    val state = viewModel.listViewState
    Scaffold(
        topBar = { TopBarComponent(navigateToSettings) },
        floatingActionButton = {
            FloatingActionButton(onClick = { navigateToEdit(PasswordInfo()) }) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar senha")
            }
        }
    ) { padding ->
        when {
            !state.isCollected -> LoadingScreen(Modifier.padding(padding))
            state.passwordList.isEmpty() -> EmptyScreen(Modifier.padding(padding))
            else -> LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
                items(state.passwordList, key = { it.id }) { password ->
                    PasswordListItem(password, navigateToEdit)
                }
            }
        }
    }
}

@Composable
private fun EmptyScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Nenhuma senha cadastrada")
        Text("Use o botão + para adicionar a primeira.")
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
private fun PasswordListItem(password: PasswordInfo, navigateToEdit: (PasswordInfo) -> Unit) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { navigateToEdit(password) }
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(36.dp)
            )
            Column(modifier = Modifier.weight(1f).padding(start = 16.dp)) {
                Text(password.name, style = MaterialTheme.typography.titleMedium)
                Text(password.login, style = MaterialTheme.typography.bodyMedium)
            }
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null
            )
        }
        HorizontalDivider()
    }
}