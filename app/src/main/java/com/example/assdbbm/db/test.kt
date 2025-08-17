package com.example.assdbbm.db

import android.util.Log
import androidx.room.Database
import kotlinx.coroutines.*
import java.util.*

fun testDatabase(context: android.content.Context) {
    val db = MyDatabase.getDatabase(context)
    val projectDao = db.taskDao()

    CoroutineScope(Dispatchers.IO).launch {
        // Add a project
        val projectId = projectDao.insertProject(
            Project(0,title = "AI Project",1)
        )

        // Add tasks
        projectDao.insertTask(Task(0,description = "Collect dataset",Date()))
            projectDao.insertTask(Task(1,description = "Train model",date = Date()))

        // Fetch ProjectWithTasks
        val result = projectDao.getProjectsWithTasks(1)
        Log.d("DB_TEST", "Project with Tasks: $result")
    }
}
