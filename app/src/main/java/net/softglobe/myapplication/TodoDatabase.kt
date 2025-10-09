package net.softglobe.myapplication

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Todo::class], version = 1)
abstract class TodoDatabase : RoomDatabase() {
    abstract val todoDao : TodoDao

    companion object {
        private var instance : TodoDatabase? = null

        fun getInstance(context: Context) : TodoDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(context, TodoDatabase::class.java, "todo_database.db").build()
            }
            return instance!!
        }
    }
}