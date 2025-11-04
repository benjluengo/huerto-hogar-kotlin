package com.example.huerto_hogar_ev2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.huerto_hogar_ev2.data.room.AppDatabase
import com.example.huerto_hogar_ev2.navigation.AppNavigation
import com.example.huerto_hogar_ev2.ui.theme.Huerto_hogar_ev2Theme

class MainActivity : ComponentActivity() {
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "huerto_hogar_db"
        ).build()

        setContent {
            Huerto_hogar_ev2Theme {
                AppNavigation(cartDao = database.cartDao())
            }
        }
    }
}
