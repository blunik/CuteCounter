package com.example.cutecounter

import android.app.Application
import androidx.room.Room
import com.example.cutecounter.data.db.CounterDatabase

class App: Application() {
    override fun onCreate() {
        super.onCreate()
    }
}