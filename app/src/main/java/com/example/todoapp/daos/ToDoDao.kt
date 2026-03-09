package com.example.todoapp.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.todoapp.entities.Task

@Dao
interface TaskDao {
    @Insert
    fun addToDo(toDo : Task)

    @Delete
    fun deleteTask(task: Task)
    @Update
    fun updateTask(task :Task)
    @Query("Select * from Task")
    fun getAllTasks() : List<Task>
    @Query("Select * from Task where date = :filterDate ")
    fun getTaskByDate(filterDate : Long) : List<Task>
}