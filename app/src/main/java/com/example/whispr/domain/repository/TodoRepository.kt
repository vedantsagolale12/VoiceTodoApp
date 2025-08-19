package com.example.whispr.domain.repository

import com.example.whispr.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun observeTodos(): Flow<List<Todo>>
    suspend fun getById(id: Long): Todo?
    suspend fun add(todo: Todo): Long
    suspend fun update(todo: Todo)
    suspend fun delete(id: Long)
}