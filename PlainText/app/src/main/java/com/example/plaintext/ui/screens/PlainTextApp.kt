package com.example.plaintext.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.plaintext.ui.screens.login.Login_screen
import com.example.plaintext.ui.screens.preferences.SettingsScreen
import com.example.plaintext.ui.viewmodel.PreferencesViewModel

@Composable
fun PlainTextApp(appState: JetcasterAppState = rememberJetcasterAppState()) {
    val navController = appState.navController
    val preferencesViewModel: PreferencesViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Screen.Login) {
        composable<Screen.Login> {
            Login_screen(
                navigateToList = {
                    navController.navigate(Screen.List) {
                        popUpTo(Screen.Login) { inclusive = true }
                    }
                },
                viewModel = preferencesViewModel
            )
        }
        composable<Screen.Preferences> {
            SettingsScreen(viewModel = preferencesViewModel)
        }
        composable<Screen.List> {
            // TODO: tela provisória. Será substituída pela ListView real
            // no commit "6.2 - List Navegação".
            Text("Login realizado com sucesso!")
        }
    }
}