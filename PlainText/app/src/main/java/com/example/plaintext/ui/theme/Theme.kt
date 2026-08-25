package com.example.plaintext.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PlainOrange,
    onPrimary = Color(0xFF3A2416),
    secondary = PlainGreen,
    onSecondary = Color(0xFF1A2400),
    tertiary = PlainGreenDark,
    background = PlainDarkBackground,
    surface = PlainDarkSurface,
    onBackground = PlainOnDark,
    onSurface = PlainOnDark,
)

private val LightColorScheme = lightColorScheme(
    primary = PlainOrangeDark,
    onPrimary = Color.White,
    secondary = PlainGreen,
    onSecondary = Color.White,
    tertiary = PlainGreenDark,
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
)

@Composable
fun PlainTextTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Desligamos as cores dinâmicas (Material You) por padrão: assim o app
    // mantém a identidade visual do PlainText (verde + laranja dos slides)
    // em qualquer aparelho, em vez de variar com o papel de parede do usuário.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}