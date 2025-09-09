package org.amper.ridercom.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import org.amper.ridercom.theme.font.Typography

@Composable
fun RiderComTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorTheme,
        typography = Typography,
        content = content
    )
}

val ColorScheme @Composable get() = if(isSystemInDarkTheme()) DarkColorTheme else LightColorTheme

val LightColorTheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    secondary = Surface,
    onSecondary = OnSurface,
    background = Background,
    onBackground = Primary,
    onSurface = OnSurface,
    surface = Surface,
)

val DarkColorTheme = darkColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    secondary = Surface,
    onSecondary = OnSurface,
    background = Background,
    onBackground = Primary,
    onSurface = OnSurface,
    surface = Surface,
)