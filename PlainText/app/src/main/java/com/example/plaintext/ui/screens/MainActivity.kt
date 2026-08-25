package com.example.plaintext.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.plaintext.ui.theme.PlainTextTheme

// TODO: este é o esqueleto inicial do projeto. A navegação e as telas reais
// (Login, Preferências, Lista, Edição) serão adicionadas nos próximos commits.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlainTextTheme {
                Scaffold { padding ->
                    Text("PlainText", modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}