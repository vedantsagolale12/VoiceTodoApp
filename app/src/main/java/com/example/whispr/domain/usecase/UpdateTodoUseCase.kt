package com.example.whispr.domain.usecase

import com.example.whispr.domain.model.Todo
import com.example.whispr.domain.repository.TodoRepository
import javax.inject.Inject

class UpdateTodoUseCase @Inject constructor(
    private val repo: TodoRepository
) {
    suspend operator fun invoke(todo: Todo) = repo.update(todo)
}