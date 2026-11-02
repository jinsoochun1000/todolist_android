package com.tkinfo.todolist.data

import kotlinx.coroutines.flow.Flow

/**
 * 데이터 소스와 ViewModel 간의 데이터 중개자 역할을 하는 Repository
 */
class TodoRepository(private val todoDao: TodoDao) {

    val allTodos: Flow<List<TodoEntity>> = todoDao.getAllTodos()

    suspend fun insert(title: String) {
        if (title.isNotBlank()) {
            todoDao.insertTodo(TodoEntity(title = title.trim()))
        }
    }

    suspend fun update(todo: TodoEntity) {
        todoDao.updateTodo(todo)
    }

    suspend fun delete(todo: TodoEntity) {
        todoDao.deleteTodo(todo)
    }
}

