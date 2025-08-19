package com.example.whispr.domain.usecase

import com.example.whispr.domain.repository.TodoRepository
import javax.inject.Inject

class DeleteTodoUseCase @Inject constructor(
    private val repo: TodoRepository
) {
    suspend operator fun invoke(id: Long) = repo.delete(id)
}