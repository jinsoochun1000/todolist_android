package com.tkinfo.todolist.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.tkinfo.todolist.data.AppDatabase
import com.tkinfo.todolist.data.TodoEntity
import com.tkinfo.todolist.data.TodoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Todo UI 상태를 관리하고 비즈니스 로직을 수행하는 ViewModel
 */
class TodoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TodoRepository

    /**
     * DB의 Todo 목록을 실시간으로 구독하는 StateFlow
     */
    val todoList: StateFlow<List<TodoEntity>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = TodoRepository(database.todoDao())
        todoList = repository.allTodos.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    /**
     * 새 Todo 항목 추가
     */
    fun addTodo(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.insert(title)
        }
    }

    /**
     * 완료 상태 토글
     */
    fun toggleTodo(todo: TodoEntity) {
        viewModelScope.launch {
            repository.update(todo.copy(isCompleted = !todo.isCompleted))
        }
    }

    /**
     * Todo 항목 삭제
     */
    fun deleteTodo(todo: TodoEntity) {
        viewModelScope.launch {
            repository.delete(todo)
        }
    }
}

/**
 * TodoViewModel 인스턴스 생성을 위한 Factory 클래스
 */
class TodoViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            return TodoViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

