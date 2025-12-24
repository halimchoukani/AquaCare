package com.halimchoukani.aquacarenour.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(viewModel: WaterViewModel) {
    val todayTotal by viewModel.todayTotal.collectAsState()
    val progress = if (viewModel.dailyGoal > 0) (todayTotal.toFloat() / viewModel.dailyGoal).coerceAtMost(1f) else 0f

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Today's Intake",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${todayTotal}ml / ${viewModel.dailyGoal}ml",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(24.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(16.dp),
                color = Color(0xFF2196F3),
                trackColor = Color(0xFFBBDEFB),
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.addWater(250) },
                modifier = Modifier.size(120.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Text("250ml")
                }
            }
        }
    }
}
