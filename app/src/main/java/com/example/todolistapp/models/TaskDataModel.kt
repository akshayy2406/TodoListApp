package com.example.todolistapp.models

data class TaskDataModel(
	val id : Long = System.currentTimeMillis(),
	val title: String,
	var status: TaskStatus = TaskStatus.NOT_STARTED
)