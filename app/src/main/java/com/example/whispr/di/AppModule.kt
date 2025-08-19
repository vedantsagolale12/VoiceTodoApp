package com.example.whispr.di

import android.app.Application
import androidx.room.Room
import com.example.whispr.data.local.AppDatabase
import com.example.whispr.data.local.TodoDao
import com.example.whispr.data.repository.TodoRepositoryImpl
import com.example.whispr.domain.repository.TodoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.example.whispr.domain.*
import com.example.whispr.domain.usecase.AddTodoUseCase
import com.example.whispr.domain.usecase.DeleteTodoUseCase
import com.example.whispr.domain.usecase.GetTodoByIdUseCase
import com.example.whispr.domain.usecase.GetTodosUseCase
import com.example.whispr.domain.usecase.UpdateTodoUseCase

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDb(app: Application): AppDatabase =
        Room.databaseBuilder(app, AppDatabase::class.java, "voice_todo.db").build()

    @Provides
    fun provideTodoDao(db: AppDatabase): TodoDao = db.todoDao()

    @Provides
    @Singleton
    fun provideRepo(dao: TodoDao): TodoRepository = TodoRepositoryImpl(dao)

    @Provides
    fun provideGetTodos(repo: TodoRepository) = GetTodosUseCase(repo)

    @Provides
    fun provideGetById(repo: TodoRepository) = GetTodoByIdUseCase(repo)

    @Provides
    fun provideAdd(repo: TodoRepository) = AddTodoUseCase(repo)

    @Provides
    fun provideUpdate(repo: TodoRepository) = UpdateTodoUseCase(repo)

    @Provides
    fun provideDelete(repo: TodoRepository) = DeleteTodoUseCase(repo)
}