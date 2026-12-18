package com.auriel.journey.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.auriel.journey.ui.components.BackButton
import com.auriel.journey.ui.components.JournalContainer

enum class Appearance(val label: String) {
    SYSTEM("System"), LIGHT("Light"), DARK("Dark")
}

@Composable
fun SettingsScreen(appearance: Appearance, onChange: (Appearance) -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    val version = remember(context) {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName
    }
    JournalContainer {
        BackButton(onBack)
        Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Settings", Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineLarge)
            Text("Appearance", Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
            Surface(shape = MaterialTheme.shapes.extraLarge) {
                Column(Modifier.selectableGroup()) {
                    Appearance.entries.forEach { mode ->
                        if (mode != Appearance.SYSTEM) HorizontalDivider(Modifier.padding(horizontal = 16.dp))
                        Row(Modifier.fillMaxWidth().selectable(
                            selected = mode == appearance, role = Role.RadioButton,
                            onClick = { onChange(mode) }
                        ).heightIn(min = 56.dp).padding(horizontal = 18.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Text(mode.label, Modifier.weight(1f))
                            RadioButton(selected = mode == appearance, onClick = null)
                        }
                    }
                }
            }
            Text("About", Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
            Surface(shape = MaterialTheme.shapes.extraLarge) {
                Column(Modifier.fillMaxWidth().padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Journey", style = MaterialTheme.typography.titleLarge)
                    Text("Version $version", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("A private journal by Auriel. Your entries stay on this device.")
                    HorizontalDivider()
                    Text("Based on the original Journey by Rahul Marban (Rahuletto).")
                    Text("Android app · Apache 2.0\nOriginal app · MIT\nInter · SIL Open Font License 1.1",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
