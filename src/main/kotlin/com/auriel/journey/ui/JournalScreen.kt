package com.auriel.journey.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.saveable.rememberSaveable
import java.time.LocalDate
import com.auriel.journey.ui.components.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.time.LocalTime

@Composable
fun JournalScreen(model: JournalViewModel, appearance: Appearance, onChange: (Appearance) -> Unit) {
    var settings by rememberSaveable { mutableStateOf(false) }
    if (settings) {
        BackHandler { settings = false }
        SettingsScreen(appearance, onChange) { settings = false }
        return
    }
    var history by rememberSaveable { mutableStateOf(false) }
    val selected = model.selected
    val editing = model.editing
    if (editing != null) {
        EditEntryScreen(editing, onSave = model::edit, onDelete = { model.delete(editing) },
            onBack = { model.editing = null }, enabled = !model.writing)
        WriteError(model)
        return
    }
    BackHandler(history || selected != null) {
        if (selected != null) model.selected = null else history = false
    }
    if (history) {
        HistoryScreen(model, { history = false }) {
            model.select(it)
            history = false
        }
        return
    }
    if (selected != null) {
        EntryScreen(selected, { model.selected = null }, { model.editing = selected },
            onDelete = { model.delete(selected) }, enabled = !model.writing)
    } else JournalHome(model, { history = true }, { settings = true })

    WriteError(model)
}

@Composable
private fun JournalHome(model: JournalViewModel, openHistory: () -> Unit, openSettings: () -> Unit) {
    val day = model.day
    JournalSheet(day, model::select, timeline = {
        var retry by remember { mutableIntStateOf(0) }
        key(day, retry) {
            val flow = remember { model.timeline() }
            val state by flow.collectAsStateWithLifecycle(initialValue = null)
            when (val result = state) {
                null -> CircularProgressIndicator()
                else -> if (result.failed) {
                    TextButton(onClick = { retry++ }) { Text("Couldn’t load entries. Retry") }
                } else {
                    EntryList(result.entries, { if (!model.writing) model.selected = it },
                        onDelete = model::delete, enabled = !model.writing, onEdit = { model.editing = it })
                }
            }
        }
    }) { padding ->
        JournalContainer {
            Column(Modifier.fillMaxWidth().padding(padding).verticalScroll(rememberScrollState())) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Row(Modifier.weight(1f)) {
                        TextButton(onClick = openHistory, enabled = !model.writing) {
                            JournalIcon(com.auriel.journey.R.drawable.ic_notebook)
                            Text("History")
                        }
                        if (day != LocalDate.now()) TextButton(onClick = { model.select(LocalDate.now()) }) { Text("Today") }
                    }
                    IconButton(onClick = openSettings, enabled = !model.writing) {
                        Icon(androidx.compose.ui.res.painterResource(com.auriel.journey.R.drawable.ic_sliders),
                            contentDescription = "Settings", tint = MaterialTheme.colorScheme.primary)
                    }
                }
                JournalHeader(day)
                EntryComposer(model.draft, model.clock ?: LocalTime.now(),
                    { model.draft = it }, { model.clock = it }, model::add, enabled = !model.writing)
            }
        }
    }

}

@Composable
private fun WriteError(model: JournalViewModel) {
    if (model.failed) {
        AlertDialog(onDismissRequest = { model.failed = false },
            title = { Text("Couldn’t apply changes") },
            text = { Text("Check available storage and try again.") },
            confirmButton = { TextButton(onClick = { model.failed = false }) { Text("Close") } })
    }
}
