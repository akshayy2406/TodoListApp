package com.example.todolistapp.domain.repository

import com.example.todolistapp.models.TaskDataModel
import com.example.todolistapp.models.TaskStatus
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
	fun observeTasks(): Flow<List<TaskDataModel>>
	suspend fun addTask(title: String)
	suspend fun updateStatus(id: Long, status: TaskStatus)
	suspend fun deleteTask(task: TaskDataModel)
}


