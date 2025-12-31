package com.example.todolistapp.data.local

import androidx.room.TypeConverter
import com.example.todolistapp.models.TaskStatus

class TaskStatusConverter {
	@TypeConverter
	fun fromStatus(status: TaskStatus): String = status.name

	@TypeConverter
	fun toStatus(value: String?): TaskStatus {
		if (value.isNullOrBlank()) return TaskStatus.NOT_STARTED
		return try {
			TaskStatus.valueOf(value)
		} catch (e: IllegalArgumentException) {
			TaskStatus.NOT_STARTED
		}
	}
}