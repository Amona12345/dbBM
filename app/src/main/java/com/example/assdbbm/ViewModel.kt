package com.example.assdbbm

import android.app.Application
import androidx.lifecycle.*
import androidx.lifecycle.ViewModel
import com.example.assdbbm.db.Dao
import com.example.assdbbm.db.MyDatabase
import com.example.assdbbm.db.Project
import com.example.assdbbm.db.Task
import kotlinx.coroutines.flow.Flow

class MyViewModel(application: Application) : AndroidViewModel(application) {

    // جايب الـ database من التطبيق مباشرة
    private val database = MyDatabase.getDatabase(application)
   val taskDao = database.taskDao()

    val allProjects: LiveData<List<Project>> = taskDao.getAllProjectsOnce()

    fun getTasksForProject(): Flow<List<Task>> {
        return taskDao.getTasksForProjectFlow()
    }

}