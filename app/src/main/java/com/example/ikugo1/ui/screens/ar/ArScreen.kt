package com.example.ikugo1.ui.screens.ar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ArScreen(onBack: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Screen C: AR View", style = MaterialTheme.typography.displayMedium)
        // Note: Real AR implementation would go here (e.g., CameraX preview)
    }
}