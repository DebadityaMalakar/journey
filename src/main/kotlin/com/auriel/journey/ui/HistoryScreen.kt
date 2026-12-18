package com.auriel.journey.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.auriel.journey.ui.components.*
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@Composable
fun HistoryScreen(model: JournalViewModel, onBack: () -> Unit, onOpen: (LocalDate) -> Unit) {
    var retry by remember { mutableIntStateOf(0) }
    val flow = remember(retry) { model.history() }
    val history by flow.collectAsStateWithLifecycle(initialValue = null)
    JournalContainer {
        BackButton(onBack)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { Text("History", style = MaterialTheme.typography.headlineLarge) }
            val result = history
            when {
                result == null -> item { CircularProgressIndicator() }
                result.failed -> item {
                    TextButton(onClick = { retry++ }) { Text("Couldn’t load history. Retry") }
                }
                result.days.isEmpty() -> item {
                    Text("Your journal days will appear here when you save an entry.")
                    Button(onClick = onBack) { Text("Write an entry") }
                }
                else -> result.days.groupBy { YearMonth.from(it.date) }.forEach { (month, days) ->
                    item(key = month.toString()) {
                        Text(month.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                            Modifier.padding(top = 16.dp), style = MaterialTheme.typography.titleLarge)
                    }
                    items(days, key = { it.date.toEpochDay() }) { day ->
                        Surface(onClick = { onOpen(day.date) }, shape = MaterialTheme.shapes.large) {
                            Row(Modifier.fillMaxWidth().padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Text(day.date.format(DateTimeFormatter.ofPattern("dd")),
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.primary)
                                Column(Modifier.padding(start = 16.dp)) {
                                    Text(day.date.format(DateTimeFormatter.ofPattern("EEEE")),
                                        style = MaterialTheme.typography.bodyLarge)
                                    Text(if (day.count == 1) "1 entry" else "${day.count} entries",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
