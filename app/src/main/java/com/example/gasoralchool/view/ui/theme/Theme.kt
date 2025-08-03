package com.example.gasoralchool.view.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
  primary = Color(0xFF004225),       // Verde escuro (tema escuro)
  secondary = Color(0xFF607D8B),     // Cinza azulado
  tertiary = Color(0xFF9E9E9E),      // Cinza médio
  background = Color(0xFF004225),    // Fundo escuro
  surface = Color(0xFF1E1E1E),
  onPrimary = Color.White,
  onSecondary = Color.White,
  onTertiary = Color.Black,
  onBackground = Color.White,
  onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
  primary = Color(0xFF006837),       // Verde Petrobrás (tema claro)
  secondary = Color(0xFFFDB913),     // Amarelo Petrobrás
  tertiary = Color(0xFFEEEEEE),      // Cinza claro
  background = Color(0xFF006837),    // Fundo claro (verde)
  surface = Color.White,
  onPrimary = Color.White,
  onSecondary = Color.Black,
  onTertiary = Color.Black,
  onBackground = Color.Black,
  onSurface = Color.Black
)

@Composable
fun GasOrAlchoolTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
