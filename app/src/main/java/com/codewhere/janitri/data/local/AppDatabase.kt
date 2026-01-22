package com.codewhere.janitri.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.codewhere.janitri.data.local.dao.VitalDao
import com.codewhere.janitri.data.local.entity.VitalEntity

@Database(entities = [VitalEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vitalDao(): VitalDao

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "vital_db"
                ).build()
                INSTANCE = instance
                instance
            }

        }

    }
}