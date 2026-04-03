package com.example.agendaadmin.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ReservaEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun reservaDao(): ReservaDao
}
