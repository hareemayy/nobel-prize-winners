package com.hareem.nobelprizewinners.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.hareem.nobelprizewinners.data.model.Laureate

@Database(
    entities = [Laureate::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NobelDatabase : RoomDatabase() {
    
    abstract fun laureateDao(): LaureateDao
    
    companion object {
        @Volatile
        private var INSTANCE: NobelDatabase? = null
        
        fun getDatabase(context: Context): NobelDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NobelDatabase::class.java,
                    "nobel_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
