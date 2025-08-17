package com.example.assdbbm.db

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Junction
import androidx.room.Relation

@Entity(
    primaryKeys = ["projectId", "taskId"]
)
data class ProjectTaskCrossRef(
    val projectId: Long,
    val taskId: Long
)
data class ProjectWithTask(
    @Embedded val project: Project,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = ProjectTaskCrossRef::class,
            parentColumn = "projectId",
            entityColumn = "taskId"
        )


    )
    val tasks:List<Task>
)
data class TaskWithProject(
    @Embedded val task: Task,
    @Relation(
        parentColumn = "id", //pk of task
        entityColumn = "id", //pk of project
        associateBy = Junction(
            value = ProjectTaskCrossRef::class,
            parentColumn = "taskId",
            entityColumn = "projectId"

        )

    )
    val project: List<Project>

)

