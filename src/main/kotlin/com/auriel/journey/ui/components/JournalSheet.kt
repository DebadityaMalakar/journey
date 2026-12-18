package com.auriel.journey.ui.components

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JournalSheet(
    day: LocalDate,
    onDayChange: (LocalDate) -> Unit,
    timeline: @Composable () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    val context = LocalContext.current
    val pickerStyle = com.auriel.journey.ui.journalPickerStyle()
    BoxWithConstraints(Modifier.fillMaxSize().imePadding()) {
        val peek = (maxHeight * 0.32f).coerceAtMost(264.dp)
        BottomSheetScaffold(
            sheetContainerColor = MaterialTheme.colorScheme.surface,
            sheetMaxWidth = 640.dp,
            sheetPeekHeight = peek,
            sheetContent = {
                TextButton(modifier = Modifier.padding(horizontal = 16.dp).heightIn(min = 48.dp).semantics { onClick(label = "Choose date", action = null) }, onClick = {
                    DatePickerDialog(context, pickerStyle, { _, year, month, date ->
                        onDayChange(LocalDate.of(year, month + 1, date))
                    }, day.year, day.monthValue - 1, day.dayOfMonth).apply {
                        datePicker.maxDate = System.currentTimeMillis()
                    }.show()
                }) {
                    JournalIcon(com.auriel.journey.R.drawable.ic_calendar)
                    Text(if (day == LocalDate.now()) "Today" else
                        day.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)),
                        style = MaterialTheme.typography.titleLarge)
                }
                Box(Modifier.fillMaxWidth().fillMaxHeight(0.7f).navigationBarsPadding()) { timeline() }
            },
            content = content
        )
    }
}
