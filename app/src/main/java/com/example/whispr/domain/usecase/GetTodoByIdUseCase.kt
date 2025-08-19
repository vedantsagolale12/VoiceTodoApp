package com.example.whispr.domain.usecase

import com.example.whispr.domain.model.Todo
import com.example.whispr.domain.repository.TodoRepository
import javax.inject.Inject

class GetTodoByIdUseCase @Inject constructor(
    private val repo: TodoRepository
) {
    suspend operator fun invoke(id: Long): Todo? = repo.getById(id)
}