package com.example.whispr.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.whispr.data.local.entity.TodoEntity

@Database(entities = [TodoEntity::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun todoDao(): TodoDao
}