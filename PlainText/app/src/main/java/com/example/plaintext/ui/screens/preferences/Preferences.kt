package com.example.plaintext.ui.screens.preferences

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.plaintext.ui.screens.login.TopBarComponent
import com.example.plaintext.ui.screens.util.PreferenceInput
import com.example.plaintext.ui.screens.util.PreferenceItem
import com.example.plaintext.ui.viewmodel.PreferencesViewModel

@Composable
fun SettingsScreen(viewModel: PreferencesViewModel = hiltViewModel()) {
    val state = viewModel.preferencesState
    Scaffold(topBar = { TopBarComponent() }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            PreferenceInput("Login padrão", "Login", "Login usado na autenticação", state.login) {
                viewModel.updateLogin(it)
            }
            PreferenceInput("Senha de acesso", "Senha", "Senha usada na autenticação", state.password) {
                viewModel.updatePassword(it)
            }
            PreferenceItem(
                title = "Preencher login",
                summary = "Preencher automaticamente o login na tela inicial",
                control = {
                    Switch(checked = state.preencher, onCheckedChange = viewModel::updatePreencher)
                }
            )
        }
    }
}
