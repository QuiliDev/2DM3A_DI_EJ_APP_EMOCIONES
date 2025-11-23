package com.example.di_ej_app_emociones.ui.theme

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
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

//He creado un ColorScheme por emoción para ordenar
//version light
val AlegriaLightColorScheme = lightColorScheme(
    primary = primaryLightAlegria,
    secondary = secondaryLightAlegria,
    tertiary = tertiaryLightAlegria
)

val TristezaLightColorScheme = lightColorScheme(
    primary = primaryLightTristeza,
    secondary = secondaryLightTristeza,
    tertiary = tertiaryLightTristeza
)

val IraLightColorScheme = lightColorScheme(
    primary = primaryLightIra,
    secondary = secondaryLightIra,
    tertiary = tertiaryLightIra
)

//Version Dark
val AlegriaDarkColorScheme = darkColorScheme(
    primary = primaryDarkAlegria,
    secondary = secondaryDarkAlegria,
    tertiary = tertiaryDarkAlegria
)

val TristezaDarkColorScheme = darkColorScheme(
    primary = primaryDarkTristeza,
    secondary = secondaryDarkTristeza,
    tertiary = tertiaryDarkTristeza
)

val IraDarkColorScheme = darkColorScheme(
    primary = primaryDarkIra,
    secondary = secondaryDarkIra,
    tertiary = tertiaryDarkIra
)


enum class Emotion {
    Alegria, Tristeza, Ira
}

@Composable
fun DI_ej_app_emocionesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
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


//He creado una copia de la funcion Theme
// para condicionar segun la alegria, se ajuste los colores
@Composable
fun EmotionTheme(
    emotion: Emotion,
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when (emotion) {
        Emotion.Alegria ->
            if (darkTheme) AlegriaDarkColorScheme else AlegriaLightColorScheme
        Emotion.Tristeza ->
            if (darkTheme) TristezaDarkColorScheme else TristezaLightColorScheme
        Emotion.Ira ->
            if (darkTheme) IraDarkColorScheme else IraLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}