package com.habittracker.app.data.repository

import kotlinx.coroutines.flow.Flow

class HabitRepository {

    private val habits = mutableListOf<String>()

    fun addHabit(name: String) {
        habits.add(name)
    }

    suspend fun getHabits(): List<String> {
        return habits.toList()
    }
}