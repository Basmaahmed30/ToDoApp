package com.example.todoapp.daos

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.todoapp.entities.Task

@Database(entities = [Task::class], version =1)
abstract class MyDatabase : RoomDatabase(){

    companion object{
       private var myDataBase : MyDatabase? = null
        fun createDataBase(context : Context): MyDatabase {
            myDataBase = Room.databaseBuilder(context, MyDatabase::class.java, "").build()
            return TODO("Provide the return value")
        }
        fun getDataBase(context : Context): MyDatabase{
            return myDataBase!!;
        }
    }
    abstract fun getToDoDao(): TaskDao
}