package org.voiceline.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.voiceline.app.R

val LineCobalt = Color(0xFF1643E8)
val SignalYellow = Color(0xFFFFD928)
val VoiceBlack = Color(0xFF111111)
val ClearWhite = Color(0xFFFFFFFF)
val QuietBlue = Color(0xFFEEF3FF)
val SoftGrey = Color(0xFFF4F5F7)
val SuccessGreen = Color(0xFF159455)
val DangerRed = Color(0xFFE63746)
// Dark enough to remain legible on inexpensive/low-contrast phone displays.
val MutedText = Color(0xFF424957)

private val LightColors = lightColorScheme(
    primary = LineCobalt,
    onPrimary = ClearWhite,
    primaryContainer = QuietBlue,
    onPrimaryContainer = VoiceBlack,
    secondary = SignalYellow,
    onSecondary = VoiceBlack,
    background = ClearWhite,
    onBackground = VoiceBlack,
    surface = ClearWhite,
    onSurface = VoiceBlack,
    surfaceVariant = SoftGrey,
    onSurfaceVariant = MutedText,
    error = DangerRed
)

val Manrope = FontFamily(Font(R.font.manrope_variable, weight = FontWeight.Normal))

private val VoiceLineTypography = Typography(
    displaySmall = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.ExtraBold, fontSize = 36.sp, lineHeight = 42.sp),
    headlineLarge = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.ExtraBold, fontSize = 30.sp, lineHeight = 36.sp),
    headlineMedium = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp),
    titleLarge = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 26.sp),
    titleMedium = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontFamily = Manrope, fontWeight = FontWeight.Bold, fontSize = 14.sp, lineHeight = 18.sp)
)

@Composable
fun VoiceLineTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = VoiceLineTypography,
        content = content
    )
}
