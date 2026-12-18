package com.auriel.journey.data

import androidx.room.Room
import com.auriel.journey.model.Entry
import java.time.LocalDate
import java.time.LocalTime
import javax.crypto.KeyGenerator
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class JournalRepositoryTest {
    @Test fun persistsEncryptedEntriesAndIsolatesDays() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val key = KeyGenerator.getInstance("AES").generateKey()
        val day = LocalDate.of(2026, 12, 18)
        val morning = Entry(day, LocalTime.of(8, 0), "Morning 🌿")
        val noon = Entry(day, LocalTime.NOON, "Lunch")
        val older = Entry(day.minusYears(1), LocalTime.NOON, "Last year")
        val edited = morning.edited("Evening", LocalTime.of(18, 30))
        fun open() = Room.databaseBuilder(context, JournalDatabase::class.java, "test.db").build()
        suspend fun withDatabase(block: suspend (JournalDatabase) -> Unit) {
            val db = open()
            try { block(db) } finally { db.close() }
        }
        fun JournalDatabase.repo() = JournalRepository(entries(), EntryCipher { key })

        withTimeout(15000) {
            withDatabase { db ->
                val repo = db.repo()
                listOf(morning, older, noon).forEach { repo.save(it) }
                assertEquals(listOf(JournalDay(day, 2), JournalDay(older.day, 1)), repo.history().first())
                val rows = db.entries().observe(day.toEpochDay()).first()
                assertEquals(2, rows.size)
                assertFalse(rows.last().body.decodeToString().contains(morning.text))
            }
            withDatabase { db ->
                val repo = db.repo()
                assertEquals(listOf(noon, morning), repo.observe(day).first())
                repo.save(edited)
                assertEquals(listOf(edited, noon), repo.observe(day).first())
                repo.delete(noon)
            }
            withDatabase { db ->
                assertEquals(listOf(edited), db.repo().observe(day).first())
                assertEquals(listOf(older), db.repo().observe(older.day).first())
            }
        }
    }
}
