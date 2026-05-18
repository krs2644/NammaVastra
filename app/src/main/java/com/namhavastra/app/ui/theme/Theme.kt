package com.namhavastra.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NammaVastraColorScheme = lightColorScheme(
    primary = Color(0xFFA0522D),          // Sienna brown (saree fabric tone)
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEDD9C0),
    onPrimaryContainer = Color(0xFF3E1C00),
    secondary = Color(0xFF6A0DAD),        // Rich purple (silk thread accent)
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE8D5F5),
    onSecondaryContainer = Color(0xFF3A005A),
    tertiary = Color(0xFF2D5A27),         // Harvest green
    onTertiary = Color.White,
    background = Color(0xFFFDF6EE),       // Warm cream (like handloom cotton)
    onBackground = Color(0xFF3E1C00),
    surface = Color(0xFFFFF8F0),
    onSurface = Color(0xFF3E1C00),
    error = Color(0xFFBF360C),
    onError = Color.White
)

@Composable
fun NammaVastraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NammaVastraColorScheme,
        content = content
    )
}