package com.example.todolistapp.domain.usecase

import com.example.todolistapp.domain.repository.TaskRepository
import com.example.todolistapp.models.TaskDataModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(
	private val repository: TaskRepository
) {
	operator fun invoke(): Flow<List<TaskDataModel>> = repository.observeTasks()
}


