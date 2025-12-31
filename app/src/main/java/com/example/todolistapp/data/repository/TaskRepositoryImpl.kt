package com.example.todolistapp.data.repository

import com.example.todolistapp.data.local.TaskDao
import com.example.todolistapp.data.local.TaskEntity
import com.example.todolistapp.domain.repository.TaskRepository
import com.example.todolistapp.models.TaskDataModel
import com.example.todolistapp.models.TaskStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
	private val dao: TaskDao
) : TaskRepository {

	override fun observeTasks(): Flow<List<TaskDataModel>> {
		return dao.observeTasks().map { list ->
			list.map { it.toDomain() }
		}
	}

	override suspend fun addTask(title: String) {
		val task = TaskEntity(
			id = System.currentTimeMillis(),
			title = title,
			status = TaskStatus.NOT_STARTED
		)

		dao.upsert(task)
	}

	override suspend fun updateStatus(id: Long, status: TaskStatus) {
		dao.updateStatus(id, status)
	}

	override suspend fun deleteTask(task: TaskDataModel) {
		dao.delete(task.toEntity())
	}
}

private fun TaskEntity.toDomain(): TaskDataModel {
	return TaskDataModel(
		id = id,
		title = title,
		status = status
	)
}

private fun TaskDataModel.toEntity(): TaskEntity {
	return TaskEntity(
		id = id,
		title = title,
		status = status
	)
}