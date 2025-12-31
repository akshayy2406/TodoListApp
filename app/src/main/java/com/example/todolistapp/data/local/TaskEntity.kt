package com.example.todolistapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.todolistapp.models.TaskStatus

@Entity(tableName = "tasks")
data class TaskEntity(
	@PrimaryKey val id: Long,
	val title: String,
	val status: TaskStatus
)