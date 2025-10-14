package net.softglobe.myapplication

import com.google.gson.annotations.SerializedName

data class User(
    val name : String = "",
    val email : String,
    @SerializedName("auth_token")
    val authToken : String = "",
    val password : String = ""
)
