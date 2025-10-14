package net.softglobe.myapplication

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiInterface {

    @POST("api/demo/login-register/register.php")
    suspend fun registerUser(@Body user: User) : Response<Result>

    @FormUrlEncoded
    @POST("api/demo/login-register/login.php")
    suspend fun loginUser(
        @Field("email") email : String,
        @Field("password") password : String
    ) : Response<LoginResponse>
}