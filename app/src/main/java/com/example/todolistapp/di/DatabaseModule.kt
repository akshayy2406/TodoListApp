package com.example.todolistapp.di

import android.content.Context
import androidx.room.Room
import com.example.todolistapp.data.local.TaskDao
import com.example.todolistapp.data.local.TodoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

	@Provides
	@Singleton
	fun provideDatabase(
		@ApplicationContext context: Context
	): TodoDatabase {
		return Room.databaseBuilder(
			context,
			TodoDatabase::class.java,
			"todo.db"
		).build()
	}

	@Provides
	fun provideTaskDao(db: TodoDatabase): TaskDao = db.taskDao()
}


