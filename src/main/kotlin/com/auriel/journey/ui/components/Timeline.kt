package com.auriel.journey.ui.components

import androidx.compose.foundation.combinedClickable
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.auriel.journey.model.Entry

@Composable
fun EntryCard(
    entry: Entry, onClick: () -> Unit, modifier: Modifier = Modifier,
    first: Boolean = true, last: Boolean = true, enabled: Boolean, onEdit: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val midpoint = with(LocalDensity.current) { MaterialTheme.typography.labelMedium.lineHeight.toDp() / 2 }
    Column(modifier.fillMaxWidth().combinedClickable(
        enabled = enabled, onClickLabel = "Open entry", onClick = onClick,
        onLongClickLabel = "Edit entry", onLongClick = onEdit, hapticFeedbackEnabled = true)
        .drawBehind {
            val x = if (layoutDirection == LayoutDirection.Ltr) 8.dp.toPx() else size.width - 8.dp.toPx()
            val center = Offset(x, (12.dp + midpoint).toPx())
            drawLine(colors.secondary.copy(alpha = 0.25f),
                if (first) center else Offset(x, 0f),
                if (last) center else Offset(x, size.height), 2.dp.toPx())
            drawCircle(colors.surface, 8.dp.toPx(), center)
            drawCircle(colors.secondary, 5.dp.toPx(), center)
            if (!first) drawCircle(colors.surface, 3.dp.toPx(), center)
        }.padding(start = 28.dp, top = 12.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(entry.time.label(), style = MaterialTheme.typography.labelMedium, color = colors.onSurfaceVariant)
        Text(entry.text, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun EntryList(entries: List<Entry>, onSelect: (Entry) -> Unit, onDelete: (Entry) -> Unit,
              enabled: Boolean, onEdit: (Entry) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxWidth(), contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)) {
        if (entries.isEmpty()) item {
            Text("No entries yet. Write a thought for this day.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        itemsIndexed(entries, key = { _, entry -> entry.id }) { index, entry ->
            Row(Modifier.fillMaxWidth().animateItem()) {
                EntryCard(entry, { onSelect(entry) }, Modifier.weight(1f), index == 0, index == entries.lastIndex,
                    enabled = enabled, onEdit = { onEdit(entry) })
                EntryActions(entry, enabled, { onEdit(entry) }, { onDelete(entry) })
            }
        }
    }
}
