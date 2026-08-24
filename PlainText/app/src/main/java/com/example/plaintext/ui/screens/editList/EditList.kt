package com.example.plaintext.ui.screens.editList

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plaintext.data.model.PasswordInfo
import com.example.plaintext.ui.screens.Screen
import com.example.plaintext.ui.screens.login.TopBarComponent

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import com.example.plaintext.ui.theme.PlainTextTheme

data class EditListState(
    val nomeState: MutableState<String>,
    val usuarioState: MutableState<String>,
    val senhaState: MutableState<String>,
    val notasState: MutableState<String>,
)

fun isPasswordEmpty(password: PasswordInfo): Boolean {
    return password.name.isEmpty() &&
            password.login.isEmpty() &&
            password.password.isEmpty() &&
            password.notes.isNullOrEmpty()
}

@Composable
fun EditList(
    args: Screen.EditList,
    navigateBack: () -> Unit,
    savePassword: (password: PasswordInfo) -> Unit
) {
    val password = args.password

    val nomeState = rememberSaveable {
        mutableStateOf(password.name)
    }

    val usuarioState = rememberSaveable {
        mutableStateOf(password.login)
    }

    val senhaState = rememberSaveable {
        mutableStateOf(password.password)
    }

    val notasState = rememberSaveable {
        mutableStateOf(password.notes.orEmpty())
    }

    val isNewPassword = isPasswordEmpty(password)

    val titulo = if (isNewPassword) {
        "Adicionar nova senha"
    } else {
        "Editar senha"
    }

    val subtitulo = if (isNewPassword) {
        "Cadastre uma nova credencial com segurança."
    } else {
        "Atualize as informações da credencial selecionada."
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopBarComponent()
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = 24.dp,
                    vertical = 20.dp
                )
        ) {

            Text(
                text = titulo,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = subtitulo,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(
                modifier = Modifier.height(28.dp)
            )

            EditInput(
                textInputLabel = "Nome",
                placeholder = "Nome do serviço",
                textInputState = nomeState
            )

            EditInput(
                textInputLabel = "Usuário",
                placeholder = "Seu usuário",
                textInputState = usuarioState
            )

            EditInput(
                textInputLabel = "Senha",
                placeholder = "Sua senha",
                textInputState = senhaState
            )

            EditInput(
                textInputLabel = "Notas",
                placeholder = "Informações adicionais",
                textInputState = notasState,
                textInputHeight = 110
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            Button(
                onClick = {
                    savePassword(
                        PasswordInfo(
                            id = password.id,
                            name = nomeState.value,
                            login = usuarioState.value,
                            password = senhaState.value,
                            notes = notasState.value.ifBlank { null }
                        )
                    )

                    navigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {



                Text(
                    text = "Salvar",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
@Composable
fun EditInput(
    textInputLabel: String,
    textInputState: MutableState<String> = mutableStateOf(""),
    textInputHeight: Int = 64,
    placeholder: String = ""
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = textInputLabel,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        OutlinedTextField(
            value = textInputState.value,
            onValueChange = {
                textInputState.value = it
            },
            placeholder = {
                Text(
                    text = placeholder,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(textInputHeight.dp),
            singleLine = textInputLabel != "Notas",
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor =
                MaterialTheme.colorScheme.onSurface,

                unfocusedTextColor =
                MaterialTheme.colorScheme.onSurface,

                focusedBorderColor =
                MaterialTheme.colorScheme.primary,

                unfocusedBorderColor =
                MaterialTheme.colorScheme.outline,

                cursorColor =
                MaterialTheme.colorScheme.primary,

                focusedContainerColor =
                MaterialTheme.colorScheme.surface,

                unfocusedContainerColor =
                MaterialTheme.colorScheme.surface,

                focusedPlaceholderColor =
                MaterialTheme.colorScheme.onSurfaceVariant,

                unfocusedPlaceholderColor =
                MaterialTheme.colorScheme.onSurfaceVariant
            )
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )
    }
}



@Preview(
    name = "Editar Senha",
    showBackground = true
)
@Composable
fun EditListPreview() {
    EditList(
        args = Screen.EditList(
            PasswordInfo(
                id = 1,
                name = "Google",
                login = "usuario@gmail.com",
                password = "123456",
                notes = "Conta principal"
            )
        ),
        navigateBack = {},
        savePassword = {}
    )
}