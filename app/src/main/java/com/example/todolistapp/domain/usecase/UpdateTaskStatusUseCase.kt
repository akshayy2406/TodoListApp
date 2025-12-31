package com.example.todolistapp.domain.usecase

import com.example.todolistapp.domain.repository.TaskRepository
import com.example.todolistapp.models.TaskStatus
import javax.inject.Inject

class UpdateTaskStatusUseCase @Inject constructor(
	private val repository: TaskRepository
) {
	suspend operator fun invoke(id: Long, status: TaskStatus) {
		repository.updateStatus(id, status)
	}
}


