package com.example.todolistapp.di

import com.example.todolistapp.data.repository.TaskRepositoryImpl
import com.example.todolistapp.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

	@Binds
	@Singleton
	abstract fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository
}


