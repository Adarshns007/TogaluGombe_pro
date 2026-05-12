package com.mindmatrix.togalugombe.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkPremiumColors = darkColorScheme(
    primary       = GoldPremium,
    onPrimary     = BgDeepNavy,
    secondary     = OrangeAccent,
    onSecondary   = Color.White,
    background    = BgDeepNavy,
    onBackground  = Color.White,
    surface       = CardNavy,
    onSurface     = Color.White,
    surfaceVariant = CardNavy,
    onSurfaceVariant = TextSecondaryDark,
    error         = ErrorRed,
)

@Composable
fun TogaluGombeTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkPremiumColors,
        typography  = AppTypography,
        content     = content
    )
}
