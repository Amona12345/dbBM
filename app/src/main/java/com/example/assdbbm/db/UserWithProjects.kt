package com.example.assdbbm.db

import androidx.room.Embedded
import androidx.room.Relation

data class UserWithProjects (
    @Embedded val user:User,

    @Relation(
        parentColumn = "id", //pk of parent (one )
        entityColumn = "ownerId" //fk mof the sec class

    )

    val subtasks:List<Project>
)