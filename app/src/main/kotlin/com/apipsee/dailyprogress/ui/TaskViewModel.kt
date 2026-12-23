package com.apipsee.dailyprogress.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apipsee.dailyprogress.data.AppDatabase
import com.apipsee.dailyprogress.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

class TaskViewModel(val db: AppDatabase) : ViewModel() {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private val _progress = MutableStateFlow(0)
    val progress: StateFlow<Int> = _progress

    init {
        loadTodayTasks()
    }

    fun loadTodayTasks() {
        viewModelScope.launch {
            val today = Clock.System.todayIn(TimeZone.currentSystemDefault()).toString()
            val taskList = db.taskDao().getTasksByDate(today)
            _tasks.value = taskList
            updateProgress(taskList)
        }
    }

    fun addTask(name: String, targetMinutes: Int) {
        viewModelScope.launch {
            val today = Clock.System.todayIn(TimeZone.currentSystemDefault()).toString()
            val task = Task(
                name = name,
                targetMinutes = targetMinutes,
                dueDate = today,
                createdAt = today
            )
            db.taskDao().insert(task)
            loadTodayTasks()
        }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch {
            db.taskDao().update(task.copy(completed = !task.completed))
            loadTodayTasks()
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            db.taskDao().delete(task)
            loadTodayTasks()
        }
    }

    private fun updateProgress(taskList: List<Task>) {
        _progress.value = if (taskList.isEmpty()) 0
        else (taskList.count { it.completed } * 100) / taskList.size
    }
}
