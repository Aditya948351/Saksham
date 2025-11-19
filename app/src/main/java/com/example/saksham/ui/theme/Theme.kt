package com.example.saksham.ui.theme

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

// Professional Indian Government Theme
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFFF9933), // Saffron
    secondary = Color(0xFF138808), // Green
    tertiary = Color(0xFF000080), // Navy Blue
    background = Color(0xFFF7F7F7), // Light Gray Background
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
)

// A high-contrast dark theme to complement the light theme
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFFB74D), // Lighter Saffron
    secondary = Color(0xFF81C784), // Lighter Green
    tertiary = Color(0xFF9FA8DA), // Lighter Navy
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color(0xFFE4E4E4),
    onSurface = Color(0xFFE4E4E4),
)

@Composable
fun SakshamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Set to false to use our custom theme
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
