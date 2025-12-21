package com.example.travelupa.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.travelupa.data.entity.ImageEntity
import com.example.travelupa.data.dao.ImageDao

@Database(
    entities = [ImageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun imageDao(): ImageDao
}
