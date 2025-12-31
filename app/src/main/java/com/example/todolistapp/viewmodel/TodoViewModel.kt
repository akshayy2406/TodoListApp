package com.example.todolistapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistapp.domain.usecase.AddTaskUseCase
import com.example.todolistapp.domain.usecase.DeleteTaskUseCase
import com.example.todolistapp.domain.usecase.GetTasksUseCase
import com.example.todolistapp.domain.usecase.UpdateTaskStatusUseCase
import com.example.todolistapp.models.TaskDataModel
import com.example.todolistapp.models.TaskStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
	private val getTasksUseCase: GetTasksUseCase,
	private val addTaskUseCase: AddTaskUseCase,
	private val deleteTaskUseCase: DeleteTaskUseCase,
	private val updateTaskStatusUseCase: UpdateTaskStatusUseCase
) : ViewModel() {

	private val _task = mutableStateListOf<TaskDataModel>()
	val task: List<TaskDataModel> = _task

	init {
		viewModelScope.launch {
			getTasksUseCase().collect { list ->
				_task.clear()
				_task.addAll(list)
			}
		}
	}

	fun addTask(title: String) {
		if (title.isBlank()) return
		viewModelScope.launch {
			addTaskUseCase(title.trim())
		}
	}

	fun updateStatus(task: TaskDataModel, status: TaskStatus) {
		viewModelScope.launch {
			updateTaskStatusUseCase(task.id, status)
		}
	}

	fun removeTask(task: TaskDataModel) {
		viewModelScope.launch {
			deleteTaskUseCase(task)
		}
	}
}