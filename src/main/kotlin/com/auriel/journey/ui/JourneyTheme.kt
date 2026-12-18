package com.auriel.journey.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.auriel.journey.R
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

internal val Day = lightColorScheme(
    background = Color(0xFFF3F4FA), surface = Color.White,
    onBackground = Color(0xFF181B2A), onSurface = Color(0xFF181B2A),
    onSurfaceVariant = Color(0xFF585D70), primary = Color(0xFF0064D6), secondary = Color(0xFF007AFF),
    onPrimary = Color.White, error = Color(0xFFB32238)
)

internal val Night = darkColorScheme(
    background = Color(0xFF101118), surface = Color(0xFF1C1D26),
    onBackground = Color(0xFFF3F3FA), onSurface = Color(0xFFF3F3FA),
    onSurfaceVariant = Color(0xFFBABDD0), primary = Color(0xFF64B5FF), secondary = Color(0xFF0A84FF),
    onPrimary = Color(0xFF1C1D26), error = Color(0xFFFF929C)
)

internal val JournalFont = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_display_bold, FontWeight.Bold)
)

internal val JournalType = Typography().run {
    copy(
        displayLarge = displayLarge.copy(fontFamily = JournalFont, fontWeight = FontWeight.Bold),
        displayMedium = displayMedium.copy(fontFamily = JournalFont, fontWeight = FontWeight.Bold),
        displaySmall = displaySmall.copy(fontFamily = JournalFont, fontWeight = FontWeight.Bold),
        headlineLarge = headlineLarge.copy(fontFamily = JournalFont, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 41.sp),
        headlineMedium = headlineMedium.copy(fontFamily = JournalFont, fontWeight = FontWeight.Bold),
        headlineSmall = headlineSmall.copy(fontFamily = JournalFont, fontWeight = FontWeight.Bold),
        titleLarge = titleLarge.copy(fontFamily = JournalFont, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
        titleMedium = titleMedium.copy(fontFamily = JournalFont, fontWeight = FontWeight.SemiBold),
        titleSmall = titleSmall.copy(fontFamily = JournalFont, fontWeight = FontWeight.SemiBold),
        bodyLarge = bodyLarge.copy(fontFamily = JournalFont, fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 25.sp),
        bodyMedium = bodyMedium.copy(fontFamily = JournalFont, fontWeight = FontWeight.Normal),
        bodySmall = bodySmall.copy(fontFamily = JournalFont, fontWeight = FontWeight.Normal),
        labelLarge = labelLarge.copy(fontFamily = JournalFont, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
        labelMedium = labelMedium.copy(fontFamily = JournalFont, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp, fontFeatureSettings = "tnum"),
        labelSmall = labelSmall.copy(fontFamily = JournalFont, fontWeight = FontWeight.SemiBold),
    )
}

@Composable
fun JourneyTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Night else Day, typography = JournalType, content = content)
}

@Composable
internal fun journalPickerStyle() = if (MaterialTheme.colorScheme == Night) {
    R.style.JourneyDarkPicker
} else {
    R.style.JourneyDate
}
