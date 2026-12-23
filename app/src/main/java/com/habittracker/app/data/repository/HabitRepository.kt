package com.habittracker.app.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class HabitRepository {

    private val habits = mutableListOf<String>()

    fun addHabit(name: String) {
        habits.add(name)
    }

    suspend fun getHabits(): List<String> {
        val result = withContext(Dispatchers.IO) {
             habits.toList()
        }
        return result
    }
}