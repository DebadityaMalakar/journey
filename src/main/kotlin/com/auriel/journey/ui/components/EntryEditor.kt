package com.auriel.journey.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.auriel.journey.model.Entry

@Composable
fun EntryEditor(entry: Entry, onSave: (Entry) -> Unit, onDelete: () -> Unit, onDismiss: () -> Unit, enabled: Boolean = true) {
    var text by remember(entry) { mutableStateOf(entry.text) }
    var time by remember(entry) { mutableStateOf(entry.time) }
    var deleting by remember(entry) { mutableStateOf(false) }
    if (deleting) {
        AlertDialog(
            onDismissRequest = { deleting = false },
            title = { Text("Delete this entry?") },
            text = { Text("You can’t undo this action.") },
            confirmButton = {
                TextButton(enabled = enabled, onClick = onDelete) { Text("Delete", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(enabled = enabled, onClick = { deleting = false }) { Text("Cancel") } }
        )
        return
    }
    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = MaterialTheme.shapes.extraLarge) {
            Column(Modifier.verticalScroll(rememberScrollState()).padding(vertical = 12.dp)) {
                Text("Edit entry", Modifier.padding(horizontal = 16.dp), style = MaterialTheme.typography.titleLarge)
                EntryComposer(text, time, { text = it }, { time = it },
                    { onSave(entry.edited(text, time)) }, saveLabel = "Save changes", enabled = enabled)
                Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    TextButton(enabled = enabled, onClick = { deleting = true }, modifier = Modifier.weight(1f)) {
                        Text("Delete", color = MaterialTheme.colorScheme.error)
                    }
                    TextButton(enabled = enabled, onClick = onDismiss, modifier = Modifier.weight(1f)) { Text("Cancel") }
                }
            }
        }
    }
}
