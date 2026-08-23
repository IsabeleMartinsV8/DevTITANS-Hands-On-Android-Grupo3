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

    val titulo = if (isPasswordEmpty(password)) {
        "Adicionar nova senha"
    } else {
        "Editar Senha"
    }

    Scaffold(
        topBar = {
            TopBarComponent()
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(vertical = 20.dp)
        ) {

            Text(
                text = titulo,
                fontSize = 24.sp,
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .padding(bottom = 20.dp)
            )

            EditInput(
                textInputLabel = "Nome",
                textInputState = nomeState
            )

            EditInput(
                textInputLabel = "Usuário",
                textInputState = usuarioState
            )

            EditInput(
                textInputLabel = "Senha",
                textInputState = senhaState
            )

            EditInput(
                textInputLabel = "Notas",
                textInputState = notasState,
                textInputHeight = 100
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
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 10.dp)
            ) {
                Text("Salvar")
            }
        }
    }

}


@Composable
fun EditInput(
    textInputLabel: String,
    textInputState: MutableState<String> = mutableStateOf(""),
    textInputHeight: Int = 60
) {
    val padding: Int = 30



    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(textInputHeight.dp)
            .padding(horizontal = padding.dp),
        horizontalArrangement = Arrangement.Center,
    ) {
        OutlinedTextField(
            value = textInputState.value,
            onValueChange = { textInputState.value = it },
            label = { Text(textInputLabel) },
            modifier = Modifier
                .height(textInputHeight.dp)
                .fillMaxWidth()
        )

    }
    Spacer(modifier = Modifier.height(10.dp))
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