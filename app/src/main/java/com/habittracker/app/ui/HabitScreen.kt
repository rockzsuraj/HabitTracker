package com.habittracker.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.habittracker.app.viewmodel.HabitViewModel

@Composable
fun HabitScreen(viewModel: HabitViewModel) {
    val count by viewModel.count.collectAsState()
    val habits by viewModel.habits.collectAsState()
    val error by viewModel.error.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isAdding by viewModel.isAdding.collectAsState()
    var habitName by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Count: ${count}",
            color = Color.Black,
            fontSize = 24.sp
        )

        Button(onClick = {
            viewModel.increment()
        }) {
            Text("Increment")
        }

        OutlinedTextField(
            value = habitName,
            onValueChange = { habitName = it },
            label = { Text("Enter habit name") }
        )

        Button(
            onClick = {
                if (habitName.isNotBlank()) {
                    viewModel.addHabit(habitName)
                    habitName = ""
                }
            },
            enabled = !isAdding
        ) {
            if (isAdding) Text("Adding...") else Text("Add Habit")
        }

        if (isLoading) {
            CircularProgressIndicator()
        } else if (error.isNotEmpty()) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(habits) { habit ->
                    Text(
                        text = habit,
                        fontSize = 18.sp,
                        color = Color.Black
                    )
                }
            }
        }
    }

}