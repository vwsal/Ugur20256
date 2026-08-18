package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ExamResultEntity::class, QuizHistoryEntity::class, ContactMessageEntity::class], version = 1, exportSchema = false)
abstract class UgurDatabase : RoomDatabase() {
    abstract fun ugurDao(): UgurDao

    companion object {
        @Volatile
        private var INSTANCE: UgurDatabase? = null

        fun getDatabase(context: Context): UgurDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UgurDatabase::class.java,
                    "ugur_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
