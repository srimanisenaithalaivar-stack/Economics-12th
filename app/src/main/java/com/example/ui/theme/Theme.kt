package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val EconomicsDarkColorScheme = darkColorScheme(
    primary = EmeraldPrimary,
    onPrimary = BgCharcoal,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = MintSoft,
    secondary = MintSecondary,
    onSecondary = BgCharcoal,
    secondaryContainer = SurfaceHighest,
    onSecondaryContainer = TextMain,
    tertiary = AmberHighlight,
    onTertiary = BgCharcoal,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = AmberHighlight,
    background = BgCharcoal,
    onBackground = TextMain,
    surface = SurfaceSecondary,
    onSurface = TextMain,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = BgCharcoal,
    surfaceContainerLow = ColorTokens.SurfaceLow,
    surfaceContainer = SurfaceSecondary,
    surfaceContainerHigh = SurfaceElevated,
    surfaceContainerHighest = SurfaceHighest,
    outline = BorderSubtle,
    outlineVariant = BorderHighlight,
    error = CoralAlert,
    onError = BgCharcoal,
    errorContainer = CoralContainer,
    onErrorContainer = CoralAlert
)

private object ColorTokens {
    val SurfaceLow = androidx.compose.ui.graphics.Color(0xFF10161A)
}

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun EconomicsProTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = false
                    isAppearanceLightNavigationBars = false
                }
            }
        }
    }

    MaterialTheme(
        colorScheme = EconomicsDarkColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
