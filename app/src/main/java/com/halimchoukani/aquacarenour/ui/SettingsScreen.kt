package com.halimchoukani.aquacarenour.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: WaterViewModel) {
    val userProfile by viewModel.userProfile.collectAsState()
    
    var goalText by remember(userProfile) { 
        mutableStateOf(userProfile?.dailyGoalMl?.toString() ?: "2000") 
    }
    var ageText by remember(userProfile) { 
        mutableStateOf(userProfile?.age?.toString() ?: "") 
    }
    var weightText by remember(userProfile) { 
        mutableStateOf(userProfile?.weight?.toString() ?: "") 
    }

    // Automatically update goal when weight changes if user wants
    // For simplicity, we'll let user override it manually here
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                actions = {
                    IconButton(onClick = {
                        val goal = goalText.toIntOrNull() ?: 2000
                        val age = ageText.toIntOrNull() ?: 0
                        val weight = weightText.toIntOrNull() ?: 0
                        if (age > 0 && weight > 0) {
                            viewModel.saveProfile(
                                userProfile?.gender ?: "Male",
                                age,
                                weight,
                                goal
                            )
                        }
                    }) {
                        Icon(Icons.Default.CheckCircle, contentDescription = "Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = ageText,
                onValueChange = { ageText = it.filter { c -> c.isDigit() } },
                label = { Text("Age") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = weightText,
                onValueChange = { 
                    weightText = it.filter { c -> c.isDigit() }
                    val w = it.toIntOrNull()
                    if (w != null && w > 0) {
                        goalText = (w * 0.033 * 1000).toInt().toString()
                    }
                },
                label = { Text("Weight (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = goalText,
                onValueChange = { goalText = it.filter { c -> c.isDigit() } },
                label = { Text("Daily Goal (ml)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                "Updating your weight will automatically recalculate your recommended daily goal (Weight * 33ml).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            Text(
                "AquaCare Nour v1.0",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}
