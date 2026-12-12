package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LanguageProgressEntity::class,
        CompletedLessonEntity::class,
        VocabProgressEntity::class,
        MistakeLogEntity::class,
        LearningHistoryEntity::class,
        AchievementEntity::class,
        DailyActivityEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class DimoDatabase : RoomDatabase() {
    abstract fun dimoDao(): DimoDao

    companion object {
        @Volatile
        private var INSTANCE: DimoDatabase? = null

        fun getInstance(context: Context): DimoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    DimoDatabase::class.java,
                    "dimo_learning.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
