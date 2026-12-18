package com.auriel.journey.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.auriel.journey.R

@Composable
fun JournalIcon(resource: Int) {
    Icon(painterResource(resource), contentDescription = null, modifier = Modifier.size(24.dp))
    Spacer(Modifier.width(6.dp))
}

@Composable
fun BackButton(onBack: () -> Unit) {
    TextButton(onClick = onBack) {
        JournalIcon(R.drawable.ic_arrow)
        Text("Back")
    }
}
