package org.imageni.core.components.ui.theme

import android.app.Activity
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

/*val LightColorScheme = lightColorScheme(
    primary = ImageniColor.Primary,
    onPrimary = ImageniColor.MainTextLight,
    background = ImageniColor.BackgroundLight,
    onBackground = ImageniColor.MainTextLight,
    surface = ImageniColor.MainContainerLight,
    onSurface = ImageniColor.MainTextLight,
    error = ImageniColor.Error,
    onError = Color.White
)*/

/*
val DarkColorScheme = darkColorScheme(
    primary = ImageniColor.Primary,
    onPrimary = ImageniColor.MainTextDark,
    background = ImageniColor.BackgroundDark,
    onBackground = ImageniColor.MainTextDark,
    surface = ImageniColor.MainContainerDark,
    onSurface = ImageniColor.MainTextDark,
    error = ImageniColor.Error,
    onError = Color.White
)
*/

val LightColorScheme = lightColorScheme(
    primary = Color(0xFF5BE877),
    onPrimary = Color(0xFF141414),

    secondary = Color(0xFF5BE877),
    onSecondary = Color(0xFF141414),

    background = Color(0xFFF9F9F9),
    onBackground = Color(0xFF141414),

    surface = Color(0xFFF2F2F2),
    onSurface = Color(0xFF141414),

    surfaceVariant = Color(0xFFF9F9F9),
    onSurfaceVariant = Color(0xFF141414),

    outline = Color(0x14000000),          // Main Stroke
    outlineVariant = Color(0x33FFFBA1),   // Primary Stroke 20%

    error = Color(0xFFFF3B3B),
    onError = Color.White,

    inverseSurface = Color(0xFF141414),
    inverseOnSurface = Color(0xFFF9F9F9),
    inversePrimary = Color(0xFF5BE877)
)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF5BE877),
    onPrimary = Color(0xFF0F0F0F),

    secondary = Color(0xFF5BE877),
    onSecondary = Color(0xFF0F0F0F),

    background = Color(0xFF0F0F0F),
    onBackground = Color(0xFFF0F6F3),

    surface = Color(0xFF151515),
    onSurface = Color(0xFFF0F6F3),

    surfaceVariant = Color(0xFF151515),
    onSurfaceVariant = Color(0xFFF0F6F3),

    outline = Color(0x14FFFFFF),          // Main Stroke
    outlineVariant = Color(0x33FFFBA1),   // Primary Stroke 20%

    error = Color(0xFFFF3B3B),
    onError = Color.Black,

    inverseSurface = Color(0xFFF0F6F3),
    inverseOnSurface = Color(0xFF0F0F0F),
    inversePrimary = Color(0xFF5BE877)
)




@Composable
fun ImageniTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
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
        typography = AppTypography,
        content = content,
    )
}