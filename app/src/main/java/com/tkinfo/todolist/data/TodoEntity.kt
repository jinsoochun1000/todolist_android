package com.tkinfo.todolist.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Todo 항목을 나타내는 Room Entity 클래스
 */
@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

