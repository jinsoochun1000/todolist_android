package com.tkinfo.todolist.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Todo 데이터베이스 접근을 위한 DAO 인터페이스
 */
@Dao
interface TodoDao {
    /**
     * 전체 Todo 목록을 Flow 형태로 조회 (최신 순 정렬)
     */
    @Query("SELECT * FROM todos ORDER BY id DESC")
    fun getAllTodos(): Flow<List<TodoEntity>>

    /**
     * 새로운 Todo 추가
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodo(todo: TodoEntity): Long

    /**
     * Todo 수정 (완료 상태 토글 등)
     */
    @Update
    suspend fun updateTodo(todo: TodoEntity)

    /**
     * Todo 항목 삭제
     */
    @Delete
    suspend fun deleteTodo(todo: TodoEntity)
}

