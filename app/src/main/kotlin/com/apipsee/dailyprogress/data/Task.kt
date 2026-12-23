package com.apipsee.dailyprogress.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDate

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String = "",
    val targetMinutes: Int,
    val loggedMinutes: Int = 0,
    val dueDate: String,
    val completed: Boolean = false,
    val createdAt: String
)

data class DailyStat(
    val date: String,
    val totalTasks: Int,
    val completedTasks: Int
) {
    val progressPercent: Int = if (totalTasks == 0) 0 else (completedTasks * 100) / totalTasks
}
