package com.example.assdbbm.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
@Dao
interface Dao {
    @Insert
    suspend fun insertUser(user:User)
    @Delete
    suspend fun deleteTask(user:User)

    @Update
    suspend fun updateTask(user:User)

    @Query("Select * from users ORDER BY id ASC")
    fun getAllTasks(): Flow<List<User>>
    @Insert
    suspend fun insertProject(project: Project)

    @Transaction
    @Query("SELECT * FROM users")
    fun getTasksWithSubTasks():Flow<List<UserWithProjects>>

    @Insert
    suspend fun insertTask(task:Task)

    @Insert
    suspend fun insertTaskProjectCrossRef(crossRef: ProjectTaskCrossRef)


    @Transaction
    @Query("SELECT * FROM tasks")
    fun getTasksWithProjects():Flow<List<TaskWithProject>>

    @Transaction
    @Query("SELECT * FROM projects WHERE id = :projectId")
    fun getProjectsWithTasks(projectId: Int):Flow<List<ProjectWithTask>>

    @Query("SELECT * FROM projects")
    fun getAllProjectsOnce(): LiveData<List<Project>>

    @Query("SELECT * FROM projects")
    fun getAllProjectsFlow(): Flow<List<Project>>

    @Query("SELECT * FROM tasks ")
    fun getTasksForProjectFlow(): Flow<List<Task>>
    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskWithAttachments(taskId: Int): TaskWithAttachments

    @Insert
    suspend fun insertAttachment(attachment: Attachment): Long
}