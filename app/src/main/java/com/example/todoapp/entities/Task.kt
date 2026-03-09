package com.example.todoapp.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    @ColumnInfo
    val title : String,
    @ColumnInfo
    val isDone: Boolean,
    @ColumnInfo
    val description : String,
    @ColumnInfo
    val date : Long ,
)
