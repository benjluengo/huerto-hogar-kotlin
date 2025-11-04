package com.example.huerto_hogar_ev2.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.huerto_hogar_ev2.data.model.CartItem

@Database(entities = [CartItem::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
}
