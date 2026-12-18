package com.auriel.journey

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.lifecycle.ViewModelProvider
import com.auriel.journey.model.Entry
import com.auriel.journey.ui.JournalViewModel
import java.time.LocalDate
import java.time.LocalTime
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class EditEntryTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()
    private val entry = Entry(LocalDate.now(), LocalTime.NOON, "Original note")

    private fun open(fromReader: Boolean) {
        ui.runOnIdle {
            val model = ViewModelProvider(ui.activity)[JournalViewModel::class.java]
            if (fromReader) model.selected = entry else model.editing = entry
        }
        if (fromReader) ui.onNodeWithContentDescription("Edit entry at", substring = true).performClick()
        ui.onNodeWithText("Edit entry").assertIsDisplayed()
        ui.onNodeWithText("History").assertDoesNotExist()
    }

    @Test fun backFromReaderOffersKeepOrDiscard() {
        open(true)
        ui.onNode(hasSetTextAction()).performTextReplacement("Changed note")
        ui.onNodeWithText("Back").performClick()
        ui.onNodeWithText("Keep editing").performClick()
        ui.onNodeWithText("Changed note").assertExists()
        ui.runOnIdle { ui.activity.onBackPressedDispatcher.onBackPressed() }
        ui.onNodeWithText("Discard changes").performClick()
        ui.onNodeWithText("Edit entry").assertDoesNotExist()
        ui.onNodeWithText(entry.text).assertExists()
    }

    @Test fun cancelledDeleteKeepsDraftAndRevertingSkipsPrompt() {
        open(false)
        ui.onNode(hasSetTextAction()).performTextReplacement("Draft")
        ui.onNodeWithContentDescription("Delete entry at", substring = true).performClick()
        ui.onNodeWithText("Cancel").performClick()
        ui.onNodeWithText("Draft").assertExists()
        ui.onNode(hasSetTextAction()).performTextReplacement(entry.text)
        ui.onNodeWithText("Back").performClick()
        ui.onNodeWithText("Leave without saving?").assertDoesNotExist()
        ui.onNodeWithText("History").assertExists()
    }
}
