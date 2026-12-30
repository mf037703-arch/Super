package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = BrandPurple,
    onPrimary = SurfaceWhite,
    primaryContainer = BrandPurpleLight,
    onPrimaryContainer = BrandPurpleDeep,
    secondary = BrandPurpleBright,
    onSecondary = SurfaceWhite,
    secondaryContainer = BrandPurpleTint,
    onSecondaryContainer = TextPrimary,
    tertiary = SuccessGreen,
    onTertiary = SurfaceWhite,
    background = BackgroundSoft,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceMuted,
    onSurfaceVariant = TextSecondary,
    outline = DividerSubtle,
    error = ErrorRed,
    onError = SurfaceWhite,
)

private val ColorPurpleSoft = androidx.compose.ui.graphics.Color(0xFFC09BFF)

private val DarkColors = darkColorScheme(
    primary = ColorPurpleSoft,
    onPrimary = BrandIndigoDark,
    primaryContainer = BrandPurpleDeep,
    onPrimaryContainer = SurfaceWhite,
    secondary = BrandPurpleBright,
    onSecondary = SurfaceWhite,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = DarkOnSurface,
    tertiary = SuccessGreen,
    onTertiary = DarkBackground,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkSurfaceVariant,
    error = ErrorRed,
    onError = SurfaceWhite,
)

val PhonePayyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun PhonePayyTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = PhonePayyTypography,
        shapes = PhonePayyShapes,
        content = content,
    )
}
