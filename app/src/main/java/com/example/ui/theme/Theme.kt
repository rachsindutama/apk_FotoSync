package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = MonoWhite,
    onPrimary = MonoOnWhite,
    primaryContainer = MonoSurfaceHigh,
    onPrimaryContainer = MonoWhite,
    secondary = MonoSilver,
    onSecondary = MonoOnWhite,
    secondaryContainer = MonoSurfaceElevated,
    onSecondaryContainer = MonoWhite,
    tertiary = MonoWhite,
    onTertiary = MonoOnWhite,
    tertiaryContainer = MonoSurfaceHigh,
    onTertiaryContainer = MonoSilver,
    background = MonoObsidian,
    onBackground = MonoWhite,
    surface = MonoSurface,
    onSurface = MonoWhite,
    surfaceVariant = MonoSurfaceElevated,
    onSurfaceVariant = MonoMuted,
    surfaceTint = Color.Transparent, // Prevent M3 tonalElevation from washing dark dialogs to flat gray
    outline = MonoFieldRim,
    outlineVariant = MonoBorder,
    error = MonoWhite,
    onError = MonoOnWhite,
    errorContainer = MonoSurfaceHigh,
    onErrorContainer = MonoWhite
)

private val LightColorScheme = lightColorScheme(
    primary = MonoObsidian,
    onPrimary = MonoWhite,
    primaryContainer = LightSurfaceElevated,
    onPrimaryContainer = MonoObsidian,
    secondary = LightTextSecondary,
    onSecondary = MonoWhite,
    secondaryContainer = LightSurfaceElevated,
    onSecondaryContainer = MonoObsidian,
    tertiary = MonoObsidian,
    onTertiary = MonoWhite,
    tertiaryContainer = LightSurfaceElevated,
    onTertiaryContainer = MonoObsidian,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceElevated,
    onSurfaceVariant = LightTextSecondary,
    surfaceTint = Color.Transparent,
    outline = LightSurfaceBorder,
    error = MonoObsidian,
    onError = MonoWhite
)

@Composable
fun FotoSyncTheme(
    darkTheme: Boolean = true, // Strict dark obsidian monochrome studio mode
    dynamicColor: Boolean = false, // Disabled to guarantee 100% black & white monochrome
    content: @Composable () -> Unit,
) {
    // Always enforce pure monochrome palette (never pull system wallpaper hues)
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

// Backward compatibility alias
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    FotoSyncTheme(darkTheme = darkTheme, dynamicColor = false, content = content)
}
