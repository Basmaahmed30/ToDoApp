package com.example.todoapp.Database

import android.app.Application
import com.example.todoapp.daos.MyDatabase

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        MyDatabase.createDataBase(context = this)

    }
}