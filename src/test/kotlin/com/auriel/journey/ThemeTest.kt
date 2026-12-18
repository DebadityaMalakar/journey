package com.auriel.journey

import androidx.compose.ui.graphics.luminance
import com.auriel.journey.ui.Day
import com.auriel.journey.ui.Night
import org.junit.Assert.assertTrue
import org.junit.Test

class ThemeTest {
    @Test fun bundledFontCoversAllMaterialRoles() {
        with(com.auriel.journey.ui.JournalType) {
            val roles = listOf(displayLarge, displayMedium, displaySmall, headlineLarge, headlineMedium,
                headlineSmall, titleLarge, titleMedium, titleSmall, bodyLarge, bodyMedium, bodySmall,
                labelLarge, labelMedium, labelSmall)
            assertTrue(roles.all { it.fontFamily == com.auriel.journey.ui.JournalFont })
        }
    }

    @Test fun readableTextInBothThemes() {
        for (scheme in listOf(Day, Night)) with(scheme) {
            val pairs = listOf(onSurface to surface, onBackground to background,
                onSurfaceVariant to surface, onSurfaceVariant to background,
                primary to surface, onPrimary to primary, error to surface)
            for ((ink, paper) in pairs) {
                val a = ink.luminance()
                val b = paper.luminance()
                val ratio = (maxOf(a, b) + 0.05f) / (minOf(a, b) + 0.05f)
                assertTrue("$ink on $paper has contrast $ratio", ratio >= 4.5f)
            }
        }
    }
}
