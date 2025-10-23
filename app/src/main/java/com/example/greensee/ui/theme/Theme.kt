package com.example.greensee.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat

private val DarkColorScheme = darkColorScheme(
    primary = GreenSeePrimary,
    secondary = GreenSeeSecondary,
    tertiary = GreenSeePrimaryDark
)

private val LightColorScheme = lightColorScheme(
    primary = GreenSeePrimary,
    onPrimary = GreenSeeTextPrimary,
    primaryContainer = GreenSeeSecondary,
    onPrimaryContainer = GreenSeeTextPrimary,
    secondary = GreenSeeSecondary,
    onSecondary = GreenSeeTextPrimary,
    tertiary = GreenSeePrimaryDark,
    onTertiary = GreenSeeTextPrimary,
    background = GreenSeeBackground,
    onBackground = GreenSeeTextPrimary,
    surface = GreenSeeSurface,
    onSurface = GreenSeeTextPrimary,
    surfaceVariant = GreenSeeSecondary,
    onSurfaceVariant = GreenSeeTextSecondary,
    outline = GreenSeeTextHint,
    error = GreenSeeError,
    onError = GreenSeeBackground
)

@Composable
fun GreenSeeTheme(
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
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            // Note: isAppearanceLightStatusBar is not available in this version
            // WindowInsetsControllerCompat(window, view).isAppearanceLightStatusBar = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
