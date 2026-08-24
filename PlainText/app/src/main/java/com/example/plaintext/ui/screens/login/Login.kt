package com.example.plaintext.ui.screens.login

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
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
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import com.example.plaintext.R
import com.example.plaintext.ui.viewmodel.PreferencesViewModel
import android.widget.Toast

//estilização
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.ui.graphics.Brush
import com.example.plaintext.ui.theme.PlainTextTheme

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size

import androidx.compose.material.icons.filled.Lock

import androidx.compose.material.icons.filled.Person

import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.TopAppBarDefaults

data class LoginState(
    val preencher: Boolean,
    val login: String,
    val navigateToSettings: () -> Unit,
    val navigateToList: (name: String) -> Unit,
    val checkCredentials: (login: String, password: String) -> Boolean,
)

data class LoginViewState(
    val login: String = "",
    val password: String = "",
    val saveLogin: Boolean = false,
    val buttonEnabled: Boolean = false
)


/*
 * Tela principal
 */

@Composable
fun Login_screen(
    navigateToSettings: () -> Unit,
    navigateToList: () -> Unit,
    preferencesViewModel: PreferencesViewModel,
    viewModel: LoginViewModel = hiltViewModel()
) {

    val state = viewModel.loginState
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopBarComponent(
                navigateToSettings = null
            )
        }
    ) { innerPadding ->

        LoginContent(
            state = state,
            onLoginChange = viewModel::updateLogin,
            onPasswordChange = viewModel::updatePassword,
            onSaveLoginChange = viewModel::updateSaveLogin,
            onSubmit = {
                val credentialsValid =
                    preferencesViewModel.checkCredentials(
                        state.login,
                        state.password
                    )

                if (credentialsValid) {
                    navigateToList()
                } else {
                    Toast.makeText(
                        context,
                        "Login/Senha invalidos",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}


/*
 * Conteúdo da tela
 */

@Composable
fun LoginContent(
    state: LoginViewState,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSaveLoginChange: (Boolean) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        LoginHeader()

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        Text(
            text = "Digite suas credenciais para continuar",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        InputBox(
            label = "Login:",
            value = state.login,
            onValueChange = onLoginChange
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        InputBox(
            label = "Senha:",
            value = state.password,
            onValueChange = onPasswordChange
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        CheckBoxInput(
            checked = state.saveLogin,
            onCheckedChange = onSaveLoginChange
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        Button(
            onClick = onSubmit,
            enabled = state.buttonEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant

            )
        ) {
            Icon(
                imageVector = Icons.Default.Send,
                contentDescription = "Enviar"
            )

            Spacer(
                modifier = Modifier.width(10.dp)
            )

            Text(
                text = "Entrar",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}


/*
 * Cabeçalho do Login
 */

@Composable
fun LoginHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF39226F),
                        Color(0xFF171735),
                        Color(0xFF622A91)
                    )
                ),
                shape = RoundedCornerShape(24.dp)
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(90.dp)
                .background(
                    color = Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "Cadeado",
                tint = Color.White,
                modifier = Modifier.size(50.dp)
            )
        }

        Spacer(
            modifier = Modifier.width(22.dp)
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "O best Keep keys\njá visto na life",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Proteja o que é importante.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/*
 * Campo de entrada
 */

@Composable
fun InputBox(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            placeholder = {
                Text(
                    text = if (isPassword) {
                        "Sua senha"
                    } else {
                        "Sua senha"
                    }
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = if (isPassword) {
                        Icons.Default.Lock
                    } else {
                        Icons.Default.Person
                    },
                    contentDescription = null
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,

                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,

                focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                unfocusedLeadingIconColor = MaterialTheme.colorScheme.primary,

                focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,

                cursorColor = MaterialTheme.colorScheme.primary,

                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            )
        )
    }
}


/*
 * Checkbox
 */

@Composable
fun CheckBoxInput(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onCheckedChange(!checked)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = MaterialTheme.colorScheme.primary,
                uncheckedColor = MaterialTheme.colorScheme.primary,
                checkmarkColor = Color.White
            )
        )

        Spacer(
            modifier = Modifier.width(6.dp)
        )

        Text(
            text = "Salvar informações de login",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

class LoginViewModel : ViewModel() {

    var loginState by mutableStateOf(LoginViewState())
        private set

    fun updateLogin(login: String) {
        loginState = loginState.copy(login = login,
        buttonEnabled = login.isNotBlank() &&
                loginState.password.isNotBlank())
    }

    fun updatePassword(password: String) {
        loginState = loginState.copy(password = password,
            buttonEnabled = loginState.login.isNotBlank() &&
                    password.isNotBlank()
        )
    }

    fun updateSaveLogin(save: Boolean) {
        loginState = loginState.copy(saveLogin = save)
    }
}

/*
 * GIF
 */

@Composable
fun GifImage() {
    val context = LocalContext.current

    val imageLoader = remember(context) {
        ImageLoader.Builder(context)
            .components {
                if (Build.VERSION.SDK_INT >= 30) {
                    add(ImageDecoderDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            }
            .build()
    }

    AsyncImage(
        model = R.drawable.cadeado,
        contentDescription = "Animação de chave",
        imageLoader = imageLoader,
        modifier = Modifier
            .width(70.dp)
            .height(70.dp)
    )
}


/*
 * Top Bar
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent(
    navigateToSettings: (() -> Unit?)? = null,
    navigateToSensores: (() -> Unit?)? = null
) {
    var expanded by remember {
        mutableStateOf(false)
    }

    val shouldShowDialog = remember {
        mutableStateOf(false)
    }

    if (shouldShowDialog.value) {
        MyAlertDialog(
            shouldShowDialog = shouldShowDialog
        )
    }

    TopAppBar(
        title = {
            Row {
                Text(
                    text = "Plain",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Text",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        },

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground,
            actionIconContentColor = MaterialTheme.colorScheme.primary
        ),

        actions = {
            if (navigateToSettings != null) {

                IconButton(
                    onClick = {
                        expanded = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Menu",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    }
                ) {

                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "Configurações",
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = {
                            navigateToSettings()
                            expanded = false
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    )

                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "Sobre",
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = {
                            shouldShowDialog.value = true
                            expanded = false
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    )
                }
            }
        }
    )
}


/*
 * Dialog
 */

@Composable
fun MyAlertDialog(
    shouldShowDialog: MutableState<Boolean>
) {
    if (shouldShowDialog.value) {
        AlertDialog(
            onDismissRequest = {
                shouldShowDialog.value = false
            },

            containerColor = MaterialTheme.colorScheme.surface,

            icon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },

            title = {
                Text(
                    text = "Sobre",
                    color = MaterialTheme.colorScheme.onSurface
                )
            },

            text = {
                Text(
                    text = "PlainText Password Manager v1.0",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },

            confirmButton = {
                Button(
                    onClick = {
                        shouldShowDialog.value = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}


/*
 * Preview
 */

@Preview(
    name = "Modo Retrato",
    showBackground = true
)
@Composable
fun PreviewUI() {
    PlainTextTheme(
        darkTheme = true,
        dynamicColor = false
    ) {
        Scaffold(
            topBar = {
                TopBarComponent()
            }
        ) { innerPadding ->

            LoginContent(
                state = LoginViewState(
                    login = "",
                    password = "",
                    saveLogin = false,
                    buttonEnabled = false
                ),
                onLoginChange = {},
                onPasswordChange = {},
                onSaveLoginChange = {},
                onSubmit = {},
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}