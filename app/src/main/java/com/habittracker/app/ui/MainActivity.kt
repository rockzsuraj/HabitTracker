package com.habittracker.app.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.habittracker.app.data.repository.HabitRepository
import com.habittracker.app.viewmodel.HabitViewModel

class MainActivity : ComponentActivity() {
    private val repository by lazy {
        HabitRepository()
    }

    private val viewModel: HabitViewModel by viewModels {
        viewModelFactory {
            initializer {
                HabitViewModel(
                    repository = repository,
                    savedStateHandle = createSavedStateHandle()
                )
            }
        }
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val activityContext = this
        val applicationContext = applicationContext

        Log.d("HabitTracker", "Activity: $activityContext")
        Log.d("HabitTracker", "Application: $applicationContext")

        Log.d("HabitTracker", "onCreate called")

        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.White
            ) {
                HabitScreen(viewModel)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("HabitTracker", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("HabitTracker", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("HabitTracker", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("HabitTracker", "onStop called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("HabitTracker", "onRestart called")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d("HabitTracker", "onDestroy called")
    }

}
