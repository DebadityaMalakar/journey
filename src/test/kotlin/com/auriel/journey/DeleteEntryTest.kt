package com.auriel.journey

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.auriel.journey.model.Entry
import com.auriel.journey.ui.EntryScreen
import com.auriel.journey.ui.JourneyTheme
import com.auriel.journey.ui.components.EntryList
import java.time.LocalDate
import java.time.LocalTime
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class DeleteEntryTest {
    @get:Rule val ui = createComposeRule()
    private val entry = Entry(LocalDate.now(), LocalTime.NOON, "First note")
    private val trash = hasContentDescription("Delete entry", substring = true)

    @Test fun timelineOnlyDeletesConfirmedRow() {
        val other = Entry(entry.day, entry.time, "Second note")
        val deleted = mutableListOf<Entry>()
        ui.setContent {
            JourneyTheme {
                EntryList(listOf(entry, other), { error("Unexpected open") }, { deleted.add(it) }, true, onEdit = { error("Unexpected edit") })
            }
        }
        ui.onAllNodes(trash)[0].performClick()
        ui.onNodeWithText("Cancel").performClick()
        ui.onNodeWithText("Delete this entry?").assertDoesNotExist()
        assertTrue(deleted.isEmpty())
        ui.onAllNodes(trash)[1].performClick()
        ui.onNodeWithText("Delete").performClick()
        ui.runOnIdle { assertEquals(listOf(other), deleted) }
    }

    @Test fun pencilAndLongPressEditTheIntendedRow() {
        val other = Entry(entry.day, entry.time, "Second note")
        val edits = mutableListOf<Entry>()
        ui.setContent {
            JourneyTheme {
                EntryList(listOf(entry, other), { error("Unexpected open") },
                    { error("Unexpected delete") }, true, onEdit = { edits.add(it) })
            }
        }
        ui.onAllNodes(hasContentDescription("Edit entry at", substring = true))[1].performClick()
        ui.onNodeWithText(entry.text).performTouchInput { longClick() }
        ui.runOnIdle { assertEquals(listOf(other, entry), edits) }
    }

    @Test fun readerRequiresConfirmation() {
        var calls = 0
        ui.setContent {
            JourneyTheme(dark = true) {
                EntryScreen(entry, {}, {}, { calls++ }, true)
            }
        }
        ui.onNode(trash).performClick()
        ui.onNodeWithText("Delete this entry?").assertIsDisplayed()
        assertEquals(0, calls)
        ui.onNodeWithText("Delete").performClick()
        ui.runOnIdle { assertEquals(1, calls) }
    }
}
