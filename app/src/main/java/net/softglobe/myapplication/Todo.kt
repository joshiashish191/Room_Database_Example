package net.softglobe.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Todo(
    val task : String,
    @PrimaryKey(autoGenerate = true)
    val id : Int? = null
)