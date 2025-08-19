package com.example.whispr.domain.usecase

import com.example.whispr.domain.model.Todo
import com.example.whispr.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTodosUseCase @Inject constructor(
    private val repo: TodoRepository
) {
    operator fun invoke(): Flow<List<Todo>> = repo.observeTodos()
}