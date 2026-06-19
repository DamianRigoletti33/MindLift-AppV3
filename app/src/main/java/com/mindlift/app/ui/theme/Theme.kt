package com.mindlift.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Shapes
import androidx.compose.material.Typography
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LightColors = lightColors(
    primary = MindLiftPrimary,
    primaryVariant = MindLiftPrimaryDark,
    secondary = MindLiftAccent,
    secondaryVariant = MindLiftPrimary,
    background = MindLiftBackground,
    surface = MindLiftCard,
    error = RiskHigh,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = MindLiftText,
    onSurface = MindLiftText,
    onError = Color.White
)

private val DarkColors = darkColors(
    primary = Color(0xFF66D2C4),
    primaryVariant = MindLiftPrimary,
    secondary = MindLiftAccent,
    background = Color(0xFF0C1716),
    surface = Color(0xFF142321),
    error = Color(0xFFFF8A80),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    onError = Color.Black
)

private val AppTypography = Typography(
    h4 = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold),
    h5 = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold),
    h6 = TextStyle(fontSize = 19.sp, fontWeight = FontWeight.SemiBold),
    subtitle1 = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold),
    body1 = TextStyle(fontSize = 16.sp),
    body2 = TextStyle(fontSize = 14.sp, color = MindLiftMuted),
    button = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
    caption = TextStyle(fontSize = 12.sp, color = MindLiftMuted)
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(28.dp)
)

@Composable
fun MindLiftTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colors = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
