package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
  primary = EditorialDarkPrimary,
  onPrimary = Color(0xFF381E72),
  primaryContainer = EditorialDarkPrimaryContainer,
  onPrimaryContainer = EditorialDarkOnPrimaryContainer,
  secondary = Color(0xFFCCC2DC),
  onSecondary = Color(0xFF332D41),
  secondaryContainer = Color(0xFF4A4458),
  onSecondaryContainer = Color(0xFFE8DEF8),
  tertiary = Color(0xFFEFB8C8),
  onTertiary = Color(0xFF492532),
  tertiaryContainer = Color(0xFF633B48),
  onTertiaryContainer = Color(0xFFFFD8E4),
  background = EditorialDarkBackground,
  onBackground = Color(0xFFE6E1E5),
  surface = EditorialDarkSurface,
  onSurface = Color(0xFFE6E1E5),
  surfaceVariant = EditorialDarkSurfaceVariant,
  onSurfaceVariant = Color(0xFFCAC4D0),
  outline = EditorialDarkOutline,
  outlineVariant = Color(0xFF49454F)
)

private val LightColorScheme = lightColorScheme(
  primary = EditorialPrimary,
  onPrimary = EditorialOnPrimary,
  primaryContainer = EditorialPrimaryContainer,
  onPrimaryContainer = EditorialOnPrimaryContainer,
  secondary = EditorialSecondary,
  onSecondary = Color.White,
  secondaryContainer = EditorialSecondaryContainer,
  onSecondaryContainer = EditorialOnSecondaryContainer,
  tertiary = EditorialTertiary,
  onTertiary = Color.White,
  tertiaryContainer = EditorialTertiaryContainer,
  onTertiaryContainer = EditorialOnTertiaryContainer,
  background = EditorialBackground,
  onBackground = EditorialOnSurface,
  surface = EditorialSurface,
  onSurface = EditorialOnSurface,
  surfaceVariant = EditorialSurfaceContainer,
  onSurfaceVariant = EditorialOnSurfaceVariant,
  outline = EditorialOutline,
  outlineVariant = EditorialOutlineVariant
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false, // Keep Editorial Aesthetic identity consistent
  content: @Composable () -> Unit,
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
