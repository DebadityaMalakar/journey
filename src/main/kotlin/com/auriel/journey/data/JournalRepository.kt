package com.auriel.journey.data

import android.content.Context
import androidx.room.Room
import com.auriel.journey.model.Entry
import java.time.LocalDate
import java.time.LocalTime
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

internal class JournalRepository(private val dao: EntryDao, private val cipher: EntryCipher) {
    fun history() = dao.history().map { days ->
        days.map { JournalDay(LocalDate.ofEpochDay(it.day), it.total) }
    }

    fun observe(day: LocalDate) = dao.observe(day.toEpochDay()).map { rows ->
        rows.map { row ->
            Entry(day, LocalTime.ofNanoOfDay(row.nanoOfDay), cipher.decrypt(row.id, row.body), row.id)
        }
    }.flowOn(Dispatchers.IO)

    suspend fun save(entry: Entry) = withContext(Dispatchers.IO) {
        require(entry.text.isNotBlank())
        dao.save(EntryRow(entry.id, entry.day.toEpochDay(), entry.time.toNanoOfDay(),
            cipher.encrypt(entry.id, entry.text)))
    }

    suspend fun delete(entry: Entry) = dao.delete(entry.id)

    companion object {
        private var instance: JournalRepository? = null

        @Synchronized
        fun get(context: Context): JournalRepository = instance ?: run {
            val db = Room.databaseBuilder(context.applicationContext, JournalDatabase::class.java, "journal.db").build()
            JournalRepository(db.entries(), EntryCipher()).also { instance = it }
        }
    }
}

data class JournalDay(val date: LocalDate, val count: Int)
