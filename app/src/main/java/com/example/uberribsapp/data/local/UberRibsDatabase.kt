package com.example.uberribsapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.uberribsapp.data.dao.ProductDao
import com.example.uberribsapp.data.entity.ProductEntity

@Database(entities = [ProductEntity::class], version = 1, exportSchema = false)
abstract class UberRibsDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: UberRibsDatabase? = null

        fun getDatabase(context: Context): UberRibsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UberRibsDatabase::class.java,
                    "uber_ribs_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}