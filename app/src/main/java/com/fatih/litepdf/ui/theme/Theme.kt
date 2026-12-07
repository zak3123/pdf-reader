package com.fatih.litepdf.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.fatih.litepdf.domain.model.ThemeMode

private val LightScheme: ColorScheme = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF8A5A00),
    secondary = androidx.compose.ui.graphics.Color(0xFF5E6268),
    tertiary = androidx.compose.ui.graphics.Color(0xFF365F91),
    surface = androidx.compose.ui.graphics.Color(0xFFFDFCF9),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFFE7E5E1),
    background = androidx.compose.ui.graphics.Color(0xFFF2F0EC),
    outline = androidx.compose.ui.graphics.Color(0xFF77746E)
)

private val DarkScheme: ColorScheme = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFFFFC45C),
    secondary = androidx.compose.ui.graphics.Color(0xFFC4C6C9),
    tertiary = androidx.compose.ui.graphics.Color(0xFFA9C7F5),
    surface = androidx.compose.ui.graphics.Color(0xFF202124),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFF303236),
    background = androidx.compose.ui.graphics.Color(0xFF17181A),
    outline = androidx.compose.ui.graphics.Color(0xFF8D9095)
)

@Composable
fun LitePdfTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit
) {
    val dark = when (themeMode) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
    }
    MaterialTheme(
        colorScheme = if (dark) DarkScheme else LightScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}
