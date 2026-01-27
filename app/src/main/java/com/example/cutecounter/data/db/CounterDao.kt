package com.example.cutecounter.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CounterDao {
    @Query("SELECT * FROM counters")
    fun observeAll(): Flow<List<CounterEntity>>

    @Insert
    suspend fun insert(counter: CounterEntity)

    @Query("UPDATE counters SET value = value + :changeValue WHERE id = :id")
    suspend fun changeValue(id: Long, changeValue: Int)

    @Query("UPDATE counters SET value = 0 WHERE id = :id")
    suspend fun reset(id: Long)

    @Query("DELETE FROM counters WHERE id = :id")
    suspend fun delete(id: Long)

}