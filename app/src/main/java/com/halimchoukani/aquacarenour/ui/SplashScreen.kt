package com.halimchoukani.aquacarenour.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplashScreen(onProfileSaved: (String, Int, Int, Int) -> Unit) {
    var gender by remember { mutableStateOf("Male") }
    var age by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var dailyGoal by remember { mutableStateOf("") }

    val radioOptions = listOf("Male", "Female")

    // Automatically calculate daily goal when weight changes
    LaunchedEffect(weight) {
        val w = weight.toIntOrNull()
        if (w != null && w > 0) {
            val calculatedGoal = (w * 0.033 * 1000).toInt()
            dailyGoal = calculatedGoal.toString()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Welcome to AquaCare") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                "Let's set up your profile",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // Gender Selection
            Column {
                Text("Select Gender", style = MaterialTheme.typography.titleMedium)
                Row(Modifier.selectableGroup()) {
                    radioOptions.forEach { text ->
                        Row(
                            Modifier
                                .selectable(
                                    selected = (text == gender),
                                    onClick = { gender = text },
                                    role = Role.RadioButton
                                )
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (text == gender),
                                onClick = null
                            )
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                }
            }

            // Age
            OutlinedTextField(
                value = age,
                onValueChange = { if (it.length <= 3) age = it.filter { char -> char.isDigit() } },
                label = { Text("Age") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // Weight
            OutlinedTextField(
                value = weight,
                onValueChange = { if (it.length <= 3) weight = it.filter { char -> char.isDigit() } },
                label = { Text("Weight (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // Daily Goal
            OutlinedTextField(
                value = dailyGoal,
                onValueChange = { if (it.length <= 5) dailyGoal = it.filter { char -> char.isDigit() } },
                label = { Text("Daily Water Goal (ml)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                supportingText = { Text("Calculated automatically: Weight * 33ml") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val ageInt = age.toIntOrNull() ?: 0
                    val weightInt = weight.toIntOrNull() ?: 0
                    val goalInt = dailyGoal.toIntOrNull() ?: 2000
                    if (ageInt > 0 && weightInt > 0) {
                        onProfileSaved(gender, ageInt, weightInt, goalInt)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = age.isNotBlank() && weight.isNotBlank() && dailyGoal.isNotBlank()
            ) {
                Text("Start Tracking")
            }
        }
    }
}
