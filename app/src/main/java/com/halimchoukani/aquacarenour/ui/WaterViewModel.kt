package com.halimchoukani.aquacarenour.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.halimchoukani.aquacarenour.data.UserProfile
import com.halimchoukani.aquacarenour.data.WaterLog
import com.halimchoukani.aquacarenour.data.WaterRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WaterViewModel(private val repository: WaterRepository) : ViewModel() {

    val todayTotal: StateFlow<Int> = repository.getTodayTotal()
        .map { it ?: 0 }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    val allLogs: StateFlow<List<WaterLog>> = repository.allLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val userProfile: StateFlow<UserProfile?> = repository.userProfile
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val dailyGoal: Int
        get() = userProfile.value?.dailyGoalMl ?: 2000

    fun addWater(amountMl: Int) {
        viewModelScope.launch {
            repository.addLog(amountMl)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearLogs()
        }
    }

    fun saveProfile(gender: String, age: Int, weight: Int, dailyGoal: Int) {
        viewModelScope.launch {
            repository.saveProfile(
                UserProfile(
                    gender = gender,
                    age = age,
                    weight = weight,
                    dailyGoalMl = dailyGoal
                )
            )
        }
    }
}

class WaterViewModelFactory(private val repository: WaterRepository) : ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WaterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WaterViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
