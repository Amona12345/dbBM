package com.example.assdbbm.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.assdbbm.Converters

@TypeConverters(Converters::class)
@Database(entities = [Task::class, Project::class,User::class, ProjectTaskCrossRef::class], version = 1, exportSchema = true)
abstract class MyDatabase : RoomDatabase() {



    abstract fun taskDao(): Dao

    companion object { // STATIC
        @Volatile
        private var INSTANCE: MyDatabase? = null

        fun getDatabase(context: Context): MyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MyDatabase::class.java,
                    "Database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }


}