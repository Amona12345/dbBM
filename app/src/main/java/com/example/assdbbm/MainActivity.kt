package com.example.assdbbm

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MyViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        viewModel = ViewModelProvider(this).get(MyViewModel::class.java)

        viewModel.allProjects.observe(this) { projects ->
            Log.d("DB_LOG", "Observed Projects: $projects")
        }


        lifecycleScope.launch {
            viewModel.getTasksForProject().collectLatest { tasks ->
                Log.d("DB_LOG", "Collected Tasks for Project 1: $tasks")
            }
        }


        lifecycleScope.launch {
            val projectsOnce = viewModel.taskDao.getAllProjectsOnce()
            Log.d("DB_LOG", "Snapshot Projects: $projectsOnce")
        }
        lifecycleScope.launch {
            val taskWithAttachments = viewModel.taskDao.getTaskWithAttachments(1)
            Log.d("DB_LOG", "Task with attachments: $taskWithAttachments")
        }
    }
}