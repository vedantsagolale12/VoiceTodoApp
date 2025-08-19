package com.example.whispr.data.mapper

import com.example.whispr.data.local.entity.TodoEntity
import com.example.whispr.domain.model.Todo

fun TodoEntity.toDomain() = Todo(
    id = id, title = title, description = description, isDone = isDone, createdAt = createdAt
)

fun Todo.toEntity() = TodoEntity(
    id = id, title = title, description = description, isDone = isDone, createdAt = createdAt
)