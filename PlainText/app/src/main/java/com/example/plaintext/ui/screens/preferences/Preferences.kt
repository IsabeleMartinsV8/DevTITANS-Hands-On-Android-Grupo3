package com.example.plaintext.ui.screens.preferences


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.plaintext.ui.screens.login.TopBarComponent
import com.example.plaintext.ui.screens.util.PreferenceInput
import com.example.plaintext.ui.screens.util.PreferenceItem
import com.example.plaintext.ui.viewmodel.PreferencesState
import com.example.plaintext.ui.viewmodel.PreferencesViewModel
import kotlinx.coroutines.delay
import com.example.plaintext.ui.theme.PlainTextTheme



@Composable
fun SettingsScreen(
    navController: NavHostController?,
    viewModel: PreferencesViewModel = hiltViewModel()
){
    val state = viewModel.preferencesState
    Scaffold(
        topBar = {
            TopBarComponent()
        }
    ){ padding ->
        SettingsContent(
            state = state,
            onLoginChange = viewModel::updateLogin,
            onPasswordChange = viewModel::updatePassword,
            onPreencherChange = viewModel::updatePreencher,
            modifier = Modifier.padding(padding)
        )
    }
}

@Composable
fun SettingsContent(
    state: PreferencesState,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onPreencherChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())){

        PreferenceInput(
            title = "Preencher Login",
            label = "Login",
            fieldValue = state.login,
            summary = "Preencher login na tela inicial"
        ){
            onLoginChange(it)
        }

        PreferenceInput(
            title = "Setar Senha",
            label = "Label",
            fieldValue = state.password,
            summary = "Senha para entrar no sistema"
        ){
            onPasswordChange(it)
        }

        PreferenceItem(
            title = "Preencher Login",
            summary = "Preencher login na tela inicial",
            onClick = {
                // deve alterar o estado que representa se o switch está ligado ou não
                onPreencherChange(!state.preencher)
            },
            control = {
                Switch(
                    checked = state.preencher, // deve ler o estado que representa se o switch está ligado ou não
                    onCheckedChange = {
                        // deve alterar o estado que representa se o switch está ligado ou não
                        onPreencherChange(it)
                    }
                )
            }
        )
    }
}

@Preview(
    name = "Tela de Preferências",
    showBackground = true
)
@Composable
fun SettingsScreenPreview() {
    PlainTextTheme (
        darkTheme = true,
        dynamicColor = false
    ){
        Scaffold(
            topBar = {
                TopBarComponent()
            }
        ) { padding ->

            SettingsContent(
                state = PreferencesState(
                    login = "devtitans",
                    password = "123",
                    preencher = true
                ),
                onLoginChange = {},
                onPasswordChange = {},
                onPreencherChange = {},
                modifier = Modifier.padding(padding)
            )
        }
    }
}