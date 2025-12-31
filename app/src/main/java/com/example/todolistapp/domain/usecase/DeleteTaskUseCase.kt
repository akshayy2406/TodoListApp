package com.example.todolistapp.domain.usecase

import com.example.todolistapp.domain.repository.TaskRepository
import com.example.todolistapp.models.TaskDataModel
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
	private val repository: TaskRepository
) {
	suspend operator fun invoke(task: TaskDataModel) {
		repository.deleteTask(task)
	}
}


