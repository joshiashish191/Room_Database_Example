package net.softglobe.myapplication

import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {

    @GET("todos")
    suspend fun getTodos() : Response<List<Todo>>
}