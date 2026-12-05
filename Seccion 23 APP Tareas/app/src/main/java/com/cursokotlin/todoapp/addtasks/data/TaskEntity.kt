package com.cursokotlin.todoapp.addtasks.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class TaskEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "task") val task: String,
    @ColumnInfo(name = "selected") var selected:Boolean = false,
)