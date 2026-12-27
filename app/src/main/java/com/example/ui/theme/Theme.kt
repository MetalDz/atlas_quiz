package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.data.AtlasStrings
import com.example.data.AtlasUiStrings
import com.example.model.AppLanguage

@Immutable
data class AtlasExtendedColors(
    val headerBg: Color,
    val headerText: Color,
    val headerMuted: Color,
    val inputBg: Color,
    val inputBorder: Color,
    val noteBg: Color,
    val noteBorder: Color,
    val diffText: Color,
    val diffBg: Color,
    val amber: Color,
    val amberBg: Color,
    val errorBg: Color,
    val errorText: Color,
    val codeBg: Color,
    val codeText: Color
)

private val LightExtended = AtlasExtendedColors(
    headerBg = AtlasNavy,
    headerText = Color.White,
    headerMuted = AtlasMintSoft,
    inputBg = AtlasInputCream,
    inputBorder = AtlasInputCreamBorder,
    noteBg = AtlasMintBg,
    noteBorder = AtlasTealBright,
    diffText = AtlasDiffGreen,
    diffBg = AtlasDiffBg,
    amber = AtlasAmber,
    amberBg = AtlasAmberSoft,
    errorBg = AtlasErrorBg,
    errorText = AtlasErrorText,
    codeBg = AtlasCodeBg,
    codeText = AtlasCodeText
)

private val DarkExtended = AtlasExtendedColors(
    headerBg = AtlasNavyDeep,
    headerText = Color.White,
    headerMuted = AtlasMintSoft,
    inputBg = AtlasDarkInput,
    inputBorder = AtlasDarkOutline,
    noteBg = AtlasDarkSurfaceHigh,
    noteBorder = AtlasDarkTeal,
    diffText = AtlasDarkTeal,
    diffBg = AtlasDarkTealContainer,
    amber = AtlasDarkAmber,
    amberBg = AtlasDarkAmberContainer,
    errorBg = AtlasDarkErrorBg,
    errorText = AtlasDarkError,
    codeBg = Color(0xFF07131C),
    codeText = AtlasCodeText
)

val LocalAtlasColors = staticCompositionLocalOf { LightExtended }
val LocalAtlasStrings = staticCompositionLocalOf<AtlasUiStrings> { AtlasStrings.ar }
val LocalAtlasLanguage = staticCompositionLocalOf { AppLanguage.AR }

private val LightColorScheme = lightColorScheme(
    primary = AtlasTeal,
    onPrimary = Color.White,
    primaryContainer = AtlasMintBg,
    onPrimaryContainer = AtlasNavy,
    secondary = AtlasNavy,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCE7EE),
    onSecondaryContainer = AtlasNavy,
    tertiary = AtlasAmber,
    onTertiary = Color.White,
    tertiaryContainer = AtlasAmberSoft,
    onTertiaryContainer = Color(0xFF5D3504),
    background = AtlasPaperBg,
    onBackground = AtlasInk,
    surface = AtlasSurfaceWhite,
    onSurface = AtlasInk,
    surfaceVariant = Color(0xFFE7EFF2),
    onSurfaceVariant = AtlasMuted,
    outline = AtlasOutline,
    outlineVariant = Color(0xFFE3EAEE),
    error = AtlasErrorText,
    errorContainer = AtlasErrorBg,
    onErrorContainer = AtlasErrorText
)

private val DarkColorScheme = darkColorScheme(
    primary = AtlasDarkTeal,
    onPrimary = AtlasNavyDeep,
    primaryContainer = AtlasDarkTealContainer,
    onPrimaryContainer = AtlasMintSoft,
    secondary = AtlasMintSoft,
    onSecondary = AtlasNavyDeep,
    secondaryContainer = AtlasDarkSurfaceHigh,
    onSecondaryContainer = AtlasDarkText,
    tertiary = AtlasDarkAmber,
    onTertiary = AtlasNavyDeep,
    tertiaryContainer = AtlasDarkAmberContainer,
    onTertiaryContainer = Color(0xFFFFDCAE),
    background = AtlasDarkBg,
    onBackground = AtlasDarkText,
    surface = AtlasDarkSurface,
    onSurface = AtlasDarkText,
    surfaceVariant = AtlasDarkSurfaceHigh,
    onSurfaceVariant = AtlasDarkMuted,
    outline = AtlasDarkOutline,
    outlineVariant = Color(0xFF1A3649),
    error = AtlasDarkError,
    errorContainer = AtlasDarkErrorBg,
    onErrorContainer = AtlasDarkError
)

private val AtlasShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp)
)

@Composable
fun AtlasTheme(
    darkTheme: Boolean = false,
    language: AppLanguage = AppLanguage.AR,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extended = if (darkTheme) DarkExtended else LightExtended
    val layoutDirection = if (language == AppLanguage.AR) LayoutDirection.Rtl else LayoutDirection.Ltr
    val strings = AtlasStrings.of(language)

    CompositionLocalProvider(
        LocalLayoutDirection provides layoutDirection,
        LocalAtlasColors provides extended,
        LocalAtlasStrings provides strings,
        LocalAtlasLanguage provides language
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AtlasShapes,
            content = content
        )
    }
}
