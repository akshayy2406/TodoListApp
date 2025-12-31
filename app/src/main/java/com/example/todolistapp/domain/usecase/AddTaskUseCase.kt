package com.example.todolistapp.domain.usecase

import com.example.todolistapp.domain.repository.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
	private val repository: TaskRepository
) {
	suspend operator fun invoke(title: String) {
		repository.addTask(title)
	}
}


