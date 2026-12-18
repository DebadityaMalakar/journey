package com.auriel.journey.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.auriel.journey.model.Entry
import com.auriel.journey.ui.components.BackButton
import com.auriel.journey.ui.components.DeleteEntryButton
import com.auriel.journey.ui.components.EntryComposer
import com.auriel.journey.ui.components.JournalContainer
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.temporal.ChronoUnit

@Composable
fun EditEntryScreen(
    entry: Entry,
    onSave: (Entry) -> Unit,
    onDelete: () -> Unit,
    onBack: () -> Unit,
    enabled: Boolean
) {
    var text by rememberSaveable(entry.id) { mutableStateOf(entry.text) }
    var time by rememberSaveable(entry.id) { mutableStateOf(entry.time) }
    var confirming by rememberSaveable(entry.id) { mutableStateOf(false) }
    // The picker only exposes minutes. Restoring the original minute keeps its exact timestamp.
    val editedTime = if (time == entry.time.truncatedTo(ChronoUnit.MINUTES)) entry.time else time
    val requestBack: () -> Unit = {
        if (enabled) {
            if (text != entry.text || editedTime != entry.time) confirming = true else onBack()
        }
    }
    BackHandler(onBack = requestBack)
    JournalContainer {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            BackButton(requestBack)
            DeleteEntryButton(entry, enabled, onDelete)
        }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Edit entry", Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineLarge)
            Text(entry.day.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)),
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            EntryComposer(text, time, { text = it }, { time = it },
                onSave = { onSave(entry.edited(text, editedTime)) },
                saveLabel = "Save changes", enabled = enabled)
        }
    }
    if (confirming) {
        AlertDialog(
            onDismissRequest = { confirming = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = { Text("Leave without saving?") },
            text = { Text("Your changes to this entry will be lost.") },
            dismissButton = {
                TextButton(onClick = { confirming = false }) { Text("Keep editing") }
            },
            confirmButton = {
                TextButton(onClick = {
                    confirming = false
                    onBack()
                }) { Text("Discard changes", color = MaterialTheme.colorScheme.error) }
            }
        )
    }
}
