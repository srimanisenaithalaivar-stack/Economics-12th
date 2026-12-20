package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ChapterProgressEntity::class,
        BookmarkEntity::class,
        TestAttemptEntity::class,
        WrongAnswerEntity::class,
        StudyLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EconomicsDatabase : RoomDatabase() {
    abstract fun economicsDao(): EconomicsDao

    companion object {
        @Volatile
        private var INSTANCE: EconomicsDatabase? = null

        fun getInstance(context: Context): EconomicsDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EconomicsDatabase::class.java,
                    "economics_pro_offline.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
