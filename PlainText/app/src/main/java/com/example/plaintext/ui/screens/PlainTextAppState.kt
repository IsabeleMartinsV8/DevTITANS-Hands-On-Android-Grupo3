package com.example.plaintext.ui.screens

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

// TODO: Screen.EditList (com o argumento Parcelable PasswordInfo) será
// adicionado no commit "7.1 - EditList Navegação", quando o modelo de
// dados já existir.
@Serializable
sealed class Screen() {

    @Serializable
    object Login;

    @Serializable
    object Preferences;

    @Serializable
    object List;
}

@Composable
fun rememberJetcasterAppState(
    navController: NavHostController = rememberNavController(),
    context: Context = LocalContext.current
) = remember(navController, context) {
    JetcasterAppState(navController, context)
}

class JetcasterAppState(
    val navController: NavHostController,
    private val context: Context
)