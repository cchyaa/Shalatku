package com.example.shalatku

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LogScreen(modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        Text("Log", style = MaterialTheme.typography.headlineMedium)
        Text("Belum ada catatan.")
    }
}

