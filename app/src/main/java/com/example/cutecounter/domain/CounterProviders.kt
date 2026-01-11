package com.example.cutecounter.domain

import android.content.Context
import androidx.room.Room
import com.example.cutecounter.data.db.CounterDatabase
import com.example.cutecounter.data.db.CounterRepositoryImpl
import com.example.cutecounter.ui.presentation.CounterViewModel

object CounterProviders {

    private var database: CounterDatabase? = null

    fun provideDatabase(context: Context): CounterDatabase {
        return database ?: synchronized(this) {
            database ?: Room.databaseBuilder(
                context.applicationContext,
                CounterDatabase::class.java,
                "counter_db"
            ).build().also { database = it }
        }
    }

    fun provideCounterRepository(context: Context): CounterRepository {
        return CounterRepositoryImpl(provideDatabase(context).counterDao())
    }

    fun provideCounterViewModel(context: Context): CounterViewModel {
        return CounterViewModel(provideCounterRepository(context))
    }
}