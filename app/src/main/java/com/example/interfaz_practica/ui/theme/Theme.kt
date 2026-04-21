package com.example.interfaz_practica.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    primary = AmarilloPrincipal,
    secondary = AmarilloOscuro,
    background = NegroPrincipal,
    surface = NegroSuave,
    onPrimary = NegroPrincipal,
    onSecondary = NegroPrincipal,
    onBackground = BlancoSuave,
    onSurface = BlancoSuave
)

@Composable
fun RestaurantAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        content = content
    )
}