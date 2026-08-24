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

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape




@Composable
fun SettingsScreen(
    navController: NavHostController?,
    viewModel: PreferencesViewModel = hiltViewModel()
) {
    val state = viewModel.preferencesState

    Scaffold(
        topBar = {
            TopBarComponent()
        }
    ) { padding ->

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
            .background(
                MaterialTheme.colorScheme.background
            )
            .verticalScroll(
                rememberScrollState()
            )
            .padding(
                horizontal = 24.dp,
                vertical = 20.dp
            )
    ) {

        Text(
            text = "Configurações",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(
            text = "Personalize suas credenciais e preferências de acesso.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        Text(
            text = "Credenciais",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline
            )
        ) {

            Column(
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                )
            ) {

                PreferenceInput(
                    title = "Login",
                    label = "Login",
                    fieldValue = state.login,
                    summary = "Defina o login utilizado para entrar no aplicativo"
                ) {
                    onLoginChange(it)
                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                PreferenceInput(
                    title = "Senha",
                    label = "Senha",
                    fieldValue = state.password,
                    summary = "Defina a senha utilizada para entrar no aplicativo"
                ) {
                    onPasswordChange(it)
                }
            }
        }

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        Text(
            text = "Preferências de login",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline
            )
        ) {

            PreferenceItem(
                title = "Preencher login",
                summary = "Preencher automaticamente o login na tela inicial",
                onClick = {
                    onPreencherChange(!state.preencher)
                },
                control = {
                    Switch(
                        checked = state.preencher,
                        onCheckedChange = {
                            onPreencherChange(it)
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor =
                            MaterialTheme.colorScheme.onPrimary,

                            checkedTrackColor =
                            MaterialTheme.colorScheme.primary,

                            uncheckedThumbColor =
                            MaterialTheme.colorScheme.onSurfaceVariant,

                            uncheckedTrackColor =
                            MaterialTheme.colorScheme.surfaceVariant,

                            uncheckedBorderColor =
                            MaterialTheme.colorScheme.outline
                        )
                    )
                }
            )
        }
    }
}

@Preview(
    name = "Tela de Preferências",
    showBackground = true
)
@Composable
fun SettingsScreenPreview() {

    PlainTextTheme(
        darkTheme = true,
        dynamicColor = false
    ) {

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