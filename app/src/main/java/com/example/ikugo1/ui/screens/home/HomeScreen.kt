package com.example.ikugo1.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onNavigateToOnGrid: () -> Unit,
    onNavigateToOffGrid: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Home Screen", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onNavigateToOnGrid) {
            Text("Go On Grid")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToOffGrid) {
            Text("Go Off Grid")
        }
    }
}