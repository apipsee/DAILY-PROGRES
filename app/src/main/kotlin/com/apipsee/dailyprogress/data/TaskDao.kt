package com.apipsee.dailyprogress.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query

@Dao
interface TaskDao {
    @Insert
    suspend fun insert(task: Task)

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("SELECT * FROM tasks WHERE dueDate = :date ORDER BY completed, name")
    suspend fun getTasksByDate(date: String): List<Task>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Int): Task

    @Query("DELETE FROM tasks WHERE dueDate = :date")
    suspend fun deleteTasksByDate(date: String)
}
