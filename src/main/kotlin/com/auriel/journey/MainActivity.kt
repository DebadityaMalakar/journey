package com.auriel.journey

import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import com.auriel.journey.ui.Appearance
import androidx.activity.viewModels
import com.auriel.journey.ui.JournalViewModel
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.auriel.journey.ui.JourneyTheme
import com.auriel.journey.ui.JournalScreen

class MainActivity : ComponentActivity() {
    private val journal by viewModels<JournalViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.JourneyTheme)
        super.onCreate(savedInstanceState)
        val preferences = getSharedPreferences("settings", MODE_PRIVATE)
        setContent {
            var appearance by remember {
                val saved = preferences.getString("appearance", null)
                mutableStateOf(Appearance.entries.firstOrNull { it.name == saved } ?: Appearance.SYSTEM)
            }
            val dark = when (appearance) {
                Appearance.SYSTEM -> isSystemInDarkTheme()
                Appearance.LIGHT -> false
                Appearance.DARK -> true
            }
            DisposableEffect(dark) {
                val bars = SystemBarStyle.auto(0, 0) { dark }
                enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
                onDispose {}
            }
            JourneyTheme(dark) {
                JournalScreen(journal, appearance) { mode ->
                    appearance = mode
                    preferences.edit().putString("appearance", mode.name).apply()
                }
            }
        }
    }
}
