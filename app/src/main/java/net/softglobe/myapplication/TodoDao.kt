package net.softglobe.myapplication

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface TodoDao {

    @Upsert
    suspend fun upsertTodo(todo: Todo)

    @Query("DELETE FROM Todo WHERE id= :id")
    suspend fun deleteTodo(id : Int) : Int

    @Query("SELECT * FROM Todo")
    suspend fun getTodoList() : List<Todo>

}