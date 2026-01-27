package com.example.cutecounter.ui.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cutecounter.domain.CounterRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CounterViewModel(
    private val repository: CounterRepository,
) : ViewModel() {

    val counters = repository.observeCounters()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    fun addCounter(name: String) {
        viewModelScope.launch {
            repository.addCounter(name)
        }
    }

    fun increment(id: Long, value: Int) {
        viewModelScope.launch { repository.increment(id, value) }
    }

    fun decrement(id: Long, value: Int) {
        viewModelScope.launch { repository.decrement(id, value) }
    }

    fun onReset(id: Long) {
        viewModelScope.launch { repository.reset(id) }
    }

    fun deleteCounter(id: Long) {
        viewModelScope.launch {
            repository.deleteCounter(id)
        }
    }
}