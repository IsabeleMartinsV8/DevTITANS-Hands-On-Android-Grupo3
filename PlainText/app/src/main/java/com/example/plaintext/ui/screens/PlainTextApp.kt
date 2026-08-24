package com.example.plaintext.ui.screens

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.plaintext.data.model.PasswordInfo
import com.example.plaintext.ui.screens.editList.EditList
import com.example.plaintext.ui.screens.hello.Hello_screen
import com.example.plaintext.ui.screens.login.Login_screen
import com.example.plaintext.ui.screens.list.ListView
import com.example.plaintext.ui.screens.preferences.SettingsScreen
import com.example.plaintext.ui.viewmodel.PreferencesViewModel
import com.example.plaintext.utils.parcelableType
import com.example.plaintext.ui.viewmodel.ListViewModel
import kotlin.reflect.typeOf

@Composable
fun PlainTextApp(
    appState: JetcasterAppState = rememberJetcasterAppState(),
    preferencesViewModel: PreferencesViewModel = hiltViewModel(),
    listViewModel: ListViewModel = hiltViewModel()

) {
    NavHost(
        navController = appState.navController,
        startDestination = Screen.Login,
    )
    {
        composable<Screen.Hello>{
            var args = it.toRoute<Screen.Hello>()
            Hello_screen(args)
        }
        composable<Screen.Login>{
            Login_screen(
                navigateToSettings = appState::navigateToPreferences,
                navigateToList = appState::navigateToList,
                preferencesViewModel = preferencesViewModel

            )
        }

        composable<Screen.Preferences> {
            SettingsScreen(
                navController = appState.navController,
                viewModel = preferencesViewModel
            )
        }

        composable<Screen.List> {
            ListView(
                navigateToAdd = {
                    appState.navigateToEditList(
                        PasswordInfo(
                            id = 0,
                            name = "",
                            login = "",
                            password = "",
                            notes = null
                        )
                    )
                },
                navigateToEdit = appState::navigateToEditList,
                navigateToSettings = appState::navigateToPreferences,
                viewModel = listViewModel
            )
        }

        composable<Screen.EditList>(
            typeMap = mapOf(typeOf<PasswordInfo>() to parcelableType<PasswordInfo>())
        ) {
            val args = it.toRoute<Screen.EditList>()
            EditList(
                args,
                navigateBack = {
                    appState.navController.popBackStack()
                },
                savePassword = { password ->
                    listViewModel.savePassword(password)
                }
            )
        }
    }
}