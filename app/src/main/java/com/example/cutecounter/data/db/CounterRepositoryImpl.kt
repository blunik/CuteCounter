package com.example.cutecounter.data.db

import com.example.cutecounter.domain.Counter
import com.example.cutecounter.domain.CounterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class CounterRepositoryImpl(
    private val dao: CounterDao,
) : CounterRepository {
    override fun observeCounters(): Flow<List<Counter>> {
        return dao.observeAll().map { counters ->
            counters.map { counter ->
                Counter(
                    id = counter.id,
                    name = counter.name,
                    value = counter.value,
                )
            }
        }
    }

    override suspend fun addCounter(name: String) {
        dao.insert(CounterEntity(name = name, value = 0))
    }

    override suspend fun increment(id: Long, value: Int) {
        dao.changeValue(id, value)
    }

    override suspend fun decrement(id: Long, value: Int) {
        dao.changeValue(id, -value)
    }

    override suspend fun reset(id: Long) {
        dao.reset(id)
    }

    override suspend fun deleteCounter(id: Long) {
        dao.delete(id)
    }
}