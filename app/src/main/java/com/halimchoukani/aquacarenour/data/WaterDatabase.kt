package com.halimchoukani.aquacarenour.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [WaterLog::class, UserProfile::class], version = 2, exportSchema = false)
abstract class WaterDatabase : RoomDatabase() {
    abstract fun waterLogDao(): WaterLogDao
    abstract fun userProfileDao(): UserProfileDao

    companion object {
        @Volatile
        private var Instance: WaterDatabase? = null

        fun getDatabase(context: Context): WaterDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, WaterDatabase::class.java, "water_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
