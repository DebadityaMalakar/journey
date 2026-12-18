package com.auriel.journey.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.auriel.journey.model.Entry
import com.auriel.journey.ui.components.*
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun EntryScreen(entry: Entry, onBack: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit, enabled: Boolean) {
    JournalContainer {
        Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            BackButton(onBack)
            Spacer(Modifier.weight(1f))
            EntryActions(entry, enabled, onEdit, onDelete)
        }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(entry.day.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)),
                style = MaterialTheme.typography.titleLarge)
            Text(entry.time.label(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            HorizontalDivider()
            SelectionContainer { Text(entry.text, style = MaterialTheme.typography.bodyLarge) }
        }
    }
}
