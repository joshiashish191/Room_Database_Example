package net.softglobe.myapplication

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface UserDao {

    @Upsert
    suspend fun insertUser(user: User)

    @Query("DELETE FROM user WHERE email= :email")
    suspend fun deleteUser(email : String) : Int

    @Query("SELECT * FROM User")
    suspend fun getUser() : List<User>

    @Query("SELECT * FROM User WHERE email= :email")
    suspend fun getUserByEmail(email: String) : User?

}