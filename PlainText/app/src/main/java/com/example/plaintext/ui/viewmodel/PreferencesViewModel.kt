package com.example.plaintext.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

// TODO: por enquanto só guarda as credenciais padrão para o login.
// Os campos e métodos da tela de Preferências entram no commit 3.1.
data class PreferencesState(
    val login: String = "devtitans",
    val password: String = "123"
)

@HiltViewModel
class PreferencesViewModel @Inject constructor() : ViewModel() {
    var preferencesState by mutableStateOf(PreferencesState())
        private set

    fun checkCredentials(login: String, password: String): Boolean =
        login == preferencesState.login && password == preferencesState.password
}