package com.auriel.journey

import com.auriel.journey.model.Entry
import java.time.LocalDate
import java.time.LocalTime
import org.junit.Assert.assertEquals
import org.junit.Test

class EntryTest {
    private val entry = Entry(LocalDate.of(2026, 12, 18), LocalTime.NOON, "Original")

    @Test fun editsKeepIdentityAndDay() {
        assertEquals(entry.copy(text = "Updated", time = LocalTime.MIDNIGHT),
            entry.edited(" Updated ", LocalTime.MIDNIGHT))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsBlankEdits() {
        entry.edited("   ", LocalTime.NOON)
    }
}
