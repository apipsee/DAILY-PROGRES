package com.apipsee.dailyprogress

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkMode
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModelProvider
import com.apipsee.dailyprogress.data.AppDatabase
import com.apipsee.dailyprogress.ui.TaskViewModel
import com.apipsee.dailyprogress.ui.screens.HomeScreen
import com.apipsee.dailyprogress.ui.theme.DarkColorScheme
import com.apipsee.dailyprogress.ui.theme.LightColorScheme

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.getInstance(this)
        viewModel = TaskViewModel(db)

        setContent {
            var isDarkMode by remember { mutableStateOf(isSystemInDarkMode()) }
            val colorScheme = if (isDarkMode) DarkColorScheme else LightColorScheme

            MaterialTheme(colorScheme = colorScheme) {
                val tasks by viewModel.tasks.collectAsState()
                val progress by viewModel.progress.collectAsState()

                HomeScreen(
                    tasks = tasks,
                    progress = progress,
                    onAddTask = { name, minutes -> viewModel.addTask(name, minutes) },
                    onToggleTask = { task -> viewModel.toggleTask(task) },
                    onDeleteTask = { task -> viewModel.deleteTask(task) }
                )
            }
        }
    }
}
