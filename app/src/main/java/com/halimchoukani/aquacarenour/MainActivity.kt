package com.halimchoukani.aquacarenour

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.halimchoukani.aquacarenour.data.WaterDatabase
import com.halimchoukani.aquacarenour.data.WaterRepository
import com.halimchoukani.aquacarenour.ui.MainScreen
import com.halimchoukani.aquacarenour.ui.WaterViewModel
import com.halimchoukani.aquacarenour.ui.WaterViewModelFactory
import com.halimchoukani.aquacarenour.ui.theme.AquaCareNourTheme

class MainActivity : ComponentActivity() {
    
    private val database by lazy { WaterDatabase.getDatabase(this) }
    private val repository by lazy { 
        WaterRepository(
            database.waterLogDao(),
            database.userProfileDao()
        ) 
    }
    private val viewModel: WaterViewModel by viewModels {
        WaterViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AquaCareNourTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}
