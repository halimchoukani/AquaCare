package com.halimchoukani.aquacarenour.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1, // We only need one profile
    val gender: String,
    val age: Int,
    val weight: Int,
    val dailyGoalMl: Int
)
