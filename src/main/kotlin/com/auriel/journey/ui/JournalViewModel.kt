package com.auriel.journey.ui

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.auriel.journey.data.JournalRepository
import com.auriel.journey.model.Entry
import java.time.LocalDate
import java.time.LocalTime
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class JournalViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = JournalRepository.get(app)
    var day by mutableStateOf(LocalDate.now())
        private set
    var draft by mutableStateOf("")
    var clock by mutableStateOf<LocalTime?>(null)
    var selected by mutableStateOf<Entry?>(null)
    var editing by mutableStateOf<Entry?>(null)
    var writing by mutableStateOf(false)
        private set
    var failed by mutableStateOf(false)

    fun select(date: LocalDate) {
        if (!writing) day = date
    }

    fun history() = repository.history().map { History(it) }.catch { emit(History(failed = true)) }

    fun timeline() = repository.observe(day)
        .map { Timeline(entries = it) }
        .catch { emit(Timeline(failed = true)) }

    fun add() {
        if (draft.isBlank()) return
        val entry = Entry(day, clock ?: LocalTime.now(), draft.trim())
        write {
            repository.save(entry)
            draft = ""
            clock = null
        }
    }

    fun edit(entry: Entry) = write { repository.save(entry) }
    fun delete(entry: Entry) = write { repository.delete(entry) }

    private fun write(action: suspend () -> Unit) {
        if (writing) return
        writing = true
        viewModelScope.launch {
            try {
                action()
                selected = null
                editing = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                failed = true
            } finally {
                writing = false
            }
        }
    }
}

data class Timeline(val entries: List<Entry> = emptyList(), val failed: Boolean = false)

data class History(val days: List<com.auriel.journey.data.JournalDay> = emptyList(), val failed: Boolean = false)
