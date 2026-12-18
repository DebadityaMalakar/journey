package com.auriel.journey.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.auriel.journey.R
import com.auriel.journey.model.Entry
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun DeleteEntryButton(entry: Entry, enabled: Boolean, onDelete: () -> Unit) {
    var confirming by remember(entry.id) { mutableStateOf(false) }
    IconButton(onClick = { confirming = true }, enabled = enabled,
        colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.error)) {
        Icon(painterResource(R.drawable.ic_bin), "Delete entry at ${entry.time.label()}")
    }
    if (confirming && enabled) {
        DeleteEntryDialog(entry, onCancel = { confirming = false }) {
            confirming = false
            onDelete()
        }
    }
}

@Composable
internal fun DeleteEntryDialog(entry: Entry, onCancel: () -> Unit, onConfirm: () -> Unit) {
    val date = entry.day.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))
    Dialog(onDismissRequest = onCancel) {
        Surface(shape = MaterialTheme.shapes.extraLarge, modifier = Modifier.widthIn(max = 340.dp)) {
            Column(Modifier.verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Delete this entry?", Modifier.semantics { heading() },
                        style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
                    Text("$date · ${entry.time.label()}", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                    Text(entry.text, maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                    Text("This can’t be undone.", textAlign = TextAlign.Center)
                }
                HorizontalDivider()
                Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                    TextButton(onClick = onCancel, modifier = Modifier.weight(1f).heightIn(min = 52.dp)) {
                        Text("Cancel")
                    }
                    VerticalDivider()
                    TextButton(onClick = onConfirm, modifier = Modifier.weight(1f).heightIn(min = 52.dp)) {
                        Text("Delete", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}
