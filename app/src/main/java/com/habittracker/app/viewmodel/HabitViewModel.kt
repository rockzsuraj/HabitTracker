package com.habittracker.app.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habittracker.app.data.repository.HabitRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class HabitViewModel(
    private val repository: HabitRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    val count = savedStateHandle.getStateFlow("count", 0)
    private val _habits = MutableStateFlow(emptyList<String>())
    val habits: StateFlow<List<String>> = _habits.asStateFlow()
    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error.asStateFlow()
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    private val _isAdding = MutableStateFlow(false)
    val isAdding: StateFlow<Boolean> = _isLoading.asStateFlow()
    fun increment() {
        savedStateHandle["count"] = count.value + 1
    }

    fun addHabit(name: String) {
        viewModelScope.launch {
            if (_isAdding.value) {
                return@launch
            }
            try {
                _isAdding.value = true
                repository.addHabit(name)
                _habits.value = repository.getHabits()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = e.message ?: "Unable to add habits"
            } finally {
                _isAdding.value = false
            }
        }
    }

    init {
        viewModelScope.launch {
            try {
                _error.value = ""
                _habits.value = repository.getHabits()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = e.message ?: "Unable to load habits"
            } finally {
                _isLoading.value = false
            }

        }
    }


}