package com.example.whispr.data.repository

import com.example.whispr.data.local.TodoDao
import com.example.whispr.data.mapper.toDomain
import com.example.whispr.data.mapper.toEntity
import com.example.whispr.domain.model.Todo
import com.example.whispr.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(
    private val dao: TodoDao
) : TodoRepository {

    override fun observeTodos(): Flow<List<Todo>> =
        dao.observeAll().map { it.map { e -> e.toDomain() } }

    override suspend fun getById(id: Long): Todo? = dao.getById(id)?.toDomain()

    override suspend fun add(todo: Todo): Long = dao.insert(todo.toEntity())

    override suspend fun update(todo: Todo) = dao.update(todo.toEntity())

    override suspend fun delete(id: Long) = dao.delete(id)
}