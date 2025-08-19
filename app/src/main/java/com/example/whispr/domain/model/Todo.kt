package com.example.whispr.domain.model

data class Todo(
    val id: Long = 0L,
    val title: String,
    val description: String = "",
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
