package com.auriel.journey.ui.components

import android.app.TimePickerDialog
import android.text.format.DateFormat
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Composable
internal fun LocalTime.label(): String =
    format(DateTimeFormatter.ofPattern(if (DateFormat.is24HourFormat(LocalContext.current)) "HH:mm" else "h:mm a"))

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EntryComposer(
    text: String,
    time: LocalTime,
    onTextChange: (String) -> Unit,
    onTimeChange: (LocalTime) -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier,
    saveLabel: String = "Save entry",
    enabled: Boolean = true
) {
    val context = LocalContext.current
    val pickerStyle = com.auriel.journey.ui.journalPickerStyle()
    val colors = MaterialTheme.colorScheme
    Surface(modifier = modifier.fillMaxWidth(), color = colors.surface, shape = MaterialTheme.shapes.extraLarge) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            BasicTextField(
                value = text, enabled = enabled, onValueChange = onTextChange,
                modifier = Modifier.fillMaxWidth().semantics { contentDescription = "Journal entry" },
                minLines = 4, maxLines = 8,
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.onSurface),
                cursorBrush = SolidColor(colors.primary)
            ) { field ->
                Box {
                    if (text.isEmpty()) Text("What’s on your mind?", color = colors.onSurfaceVariant)
                    field()
                }
            }
            HorizontalDivider(color = colors.onSurface.copy(alpha = 0.12f))
            FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                TextButton(enabled = enabled, modifier = Modifier.heightIn(min = 48.dp).semantics {
                    contentDescription = "Change entry time"
                }, onClick = {
                    TimePickerDialog(context, pickerStyle, { _, h, m -> onTimeChange(LocalTime.of(h, m)) },
                        time.hour, time.minute, DateFormat.is24HourFormat(context)).show()
                }) { JournalIcon(com.auriel.journey.R.drawable.ic_clock)
                    Text(time.label())
                }
                Button(onClick = onSave, enabled = enabled && text.isNotBlank(), modifier = Modifier.heightIn(min = 48.dp)) {
                    Text(saveLabel)
                }
            }
        }
    }
}
