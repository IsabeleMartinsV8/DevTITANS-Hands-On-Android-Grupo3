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
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import com.example.plaintext.R
import com.example.plaintext.ui.viewmodel.PreferencesViewModel


data class LoginState(
    val preencher: Boolean,
    val login: String,
    val navigateToSettings: () -> Unit,
    val navigateToList: (name: String) -> Unit,
    val checkCredentials: (login: String, password: String) -> Boolean,
)


/*
 * Tela principal
 */

@Composable
fun Login_screen(
    navigateToSettings: () -> Unit,
    navigateToList: () -> Unit,
    viewModel: PreferencesViewModel = hiltViewModel()
) {
    Scaffold(
        topBar = {
            TopBarComponent(
                navigateToSettings = navigateToSettings
            )
        }
    ) { innerPadding ->

        LoginContent(
            modifier = Modifier.padding(innerPadding)
        )
    }
}


/*
 * Conteúdo da tela
 */

@Composable
fun LoginContent(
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

        InputBox("Login:")
        InputBox("Senha:")

        CheckBoxInput()

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {}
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
    modifier: Modifier = Modifier
) {
    var textoInput by rememberSaveable {
        mutableStateOf("")
    }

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
            value = textoInput,
            onValueChange = {
                textoInput = it
            },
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
fun CheckBoxInput() {
    var estaMarcado by remember {
        mutableStateOf(false)
    }

    Row(
        modifier = Modifier
            .widthIn(max = 280.dp)
            .clickable {
                estaMarcado = !estaMarcado
            },
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = estaMarcado,
            onCheckedChange = {
                estaMarcado = it
            }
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
                navigateToSettings != null &&
                navigateToSensores != null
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
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}