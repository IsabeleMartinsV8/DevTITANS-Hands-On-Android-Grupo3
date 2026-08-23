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
                navigateToSettings = navigateToSettings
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
            .background(Color(0xFF231107)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        LoginHeader()

        Spacer(
            modifier = Modifier.height(44.dp)
        )

        Text(
            text = "Digite suas credenciais para continuar",
            color = Color(0xFFF5E9E2),
            fontSize = 16.sp
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        InputBox(
            label = "Login:",
            value = state.login,
            onValueChange = onLoginChange
        )
        InputBox(
            label = "Senha:",
            value = state.password,
            onValueChange = onPasswordChange
        )

        CheckBoxInput(
            checked = state.saveLogin,
            onCheckedChange = onSaveLoginChange
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = onSubmit,
            enabled = state.buttonEnabled
        ) {
            Icon(
                imageVector = Icons.Default.Send,
                contentDescription = "Enviar"
            )

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Text("Enviar")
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
            .height(115.dp)
            .background(Color(0xFF93C12D))
            .padding(horizontal = 32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {

        GifImage()

        Spacer(
            modifier = Modifier.width(24.dp)
        )

        Text(
            text = "O best Keep keys já visto na life",
            color = Color.White,
            fontSize = 18.sp
        )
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
    modifier: Modifier = Modifier
) {


    Row(
        modifier = modifier
            .widthIn(max = 330.dp)
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            color = Color(0xFFF5E9E2),
            modifier = Modifier.width(65.dp)
        )

        Spacer(
            modifier = Modifier.width(8.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(0xFFF5E9E2),
                unfocusedTextColor = Color(0xFFF5E9E2),
                focusedBorderColor = Color(0xFFFFB58D),
                unfocusedBorderColor = Color.Gray,
                cursorColor = Color(0xFFFFB58D)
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
            .widthIn(max = 280.dp)
            .clickable {
                onCheckedChange(!checked)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )

        Spacer(
            modifier = Modifier.width(8.dp)
        )

        Text(
            text = "Salvar informações de login",
            color = Color(0xFFF5E9E2)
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
            Text("PlainText")
        },
        actions = {
            if (
                navigateToSettings != null
            ) {
                IconButton(
                    onClick = {
                        expanded = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Menu"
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
                            Text("Configurações")
                        },
                        onClick = {
                            navigateToSettings()
                            expanded = false
                        },
                        modifier = Modifier.padding(8.dp)
                    )

                    DropdownMenuItem(
                        text = {
                            Text("Sobre")
                        },
                        onClick = {
                            shouldShowDialog.value = true
                            expanded = false
                        },
                        modifier = Modifier.padding(8.dp)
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
            title = {
                Text("Sobre")
            },
            text = {
                Text("PlainText Password Manager v1.0")
            },
            confirmButton = {
                Button(
                    onClick = {
                        shouldShowDialog.value = false
                    }
                ) {
                    Text("Ok")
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
    MaterialTheme {
        Scaffold(
            topBar = {
                TopBarComponent()
            }
        ) { innerPadding ->

            LoginContent(
                state = LoginViewState(),
                onLoginChange = {},
                onPasswordChange = {},
                onSaveLoginChange = {},
                onSubmit = {},
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}