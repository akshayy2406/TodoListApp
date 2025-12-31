package com.example.todolistapp.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.todolistapp.models.TaskStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

	@Query("SELECT * FROM tasks ORDER BY id DESC")
	fun observeTasks(): Flow<List<TaskEntity>>

	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun upsert(task: TaskEntity)

	@Query("UPDATE tasks SET status = :status WHERE id = :id")
	suspend fun updateStatus(id: Long, status: TaskStatus)

	@Delete
	suspend fun delete(task: TaskEntity)
}