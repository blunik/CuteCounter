package com.example.cutecounter.domain

import kotlinx.coroutines.flow.Flow

interface CounterRepository {
    fun observeCounters(): Flow<List<Counter>>
    suspend fun addCounter(name: String)
    suspend fun increment(id: Long, value: Int)
    suspend fun decrement(id: Long, value: Int)
    suspend fun reset(id: Long)
    suspend fun deleteCounter(id: Long)
}