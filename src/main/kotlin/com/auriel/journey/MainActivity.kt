package com.auriel.journey

import android.os.Bundle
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
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JourneyTheme { JournalScreen(journal) }
        }
    }
}
