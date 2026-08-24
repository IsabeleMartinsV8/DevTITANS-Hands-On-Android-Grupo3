package com.example.plaintext.ui.screens.list

import android.content.res.Configuration
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.plaintext.R
import com.example.plaintext.ui.screens.login.TopBarComponent
import com.example.plaintext.ui.viewmodel.ListViewModel
import com.example.plaintext.ui.viewmodel.ListViewState
import androidx.compose.foundation.overscroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.plaintext.data.model.PasswordInfo

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width

import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Surface
import androidx.compose.material3.CircularProgressIndicator
import com.example.plaintext.ui.theme.PlainTextTheme

@Composable
fun ListView(
    navigateToAdd: () -> Unit,
    navigateToEdit: (password: PasswordInfo) -> Unit,
    navigateToSettings: () -> Unit,
    viewModel: ListViewModel = hiltViewModel()
) {
    val listState = viewModel.listViewState

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        topBar = {
            TopBarComponent(
                navigateToSettings = navigateToSettings
            )
        },

        floatingActionButton = {
            AddButton(
                onClick = navigateToAdd
            )
        }
    ) { innerPadding ->

        ListItemContent(
            modifier = Modifier.padding(innerPadding),
            listState = listState,
            navigateToEdit = navigateToEdit
        )
    }
}

@Composable
fun AddButton(
    onClick: () -> Unit
) {
    FloatingActionButton(
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = RoundedCornerShape(18.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Adicionar senha"
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ListItemContent(
    modifier: Modifier,
    listState: ListViewState,
    navigateToEdit: (password: PasswordInfo) -> Unit
) {
    when {

        !listState.isCollected -> {
            LoadingScreen(
                modifier = modifier
            )
        }

        else -> {

            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Text(
                    text = "Suas senhas",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text = "${listState.passwordList.size} senhas armazenadas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(
                        bottom = 90.dp
                    )
                ) {

                    items(listState.passwordList.size) {

                        ListItem(
                            password = listState.passwordList[it],
                            navigateToEdit = navigateToEdit
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Carregando suas senhas...",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ListItem(
    password: PasswordInfo,
    navigateToEdit: (password: PasswordInfo) -> Unit
) {
    val title = password.name
    val subTitle = password.login

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                navigateToEdit(password)
            },
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 16.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(
                            alpha = 0.12f
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(
                modifier = Modifier.width(14.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text = subTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector =
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Editar senha",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}


@Preview(
    name = "Lista de Senhas",
    showBackground = true
)
@Composable
fun ListViewPreview() {

    val fakeState = ListViewState(
        passwordList = listOf(
            PasswordInfo(
                id = 1,
                name = "Google",
                login = "isabele@gmail.com",
                password = "123456",
                notes = "Conta principal"
            ),
            PasswordInfo(
                id = 2,
                name = "GitHub",
                login = "IsabeleMartinsV8",
                password = "git123",
                notes = "Conta de desenvolvimento"
            ),
            PasswordInfo(
                id = 3,
                name = "Instagram",
                login = "isabele123",
                password = "insta123",
                notes = "Conta pessoal"
            ),
            PasswordInfo(
                id = 4,
                name = "Netflix",
                login = "isabele@email.com",
                password = "netflix123",
                notes = "Streaming"
            )
        ),
        isCollected = true
    )

    PlainTextTheme(
        darkTheme = true,
        dynamicColor = false
    ) {

        Scaffold(
            containerColor =
            MaterialTheme.colorScheme.background,

            topBar = {
                TopBarComponent()
            },

            floatingActionButton = {
                AddButton(
                    onClick = {}
                )
            }
        ) { innerPadding ->

            ListItemContent(
                modifier = Modifier.padding(innerPadding),
                listState = fakeState,
                navigateToEdit = {}
            )
        }
    }
}