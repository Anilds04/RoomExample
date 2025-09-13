package com.example.rooomexample

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("quotes")
data class Quote (
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    val text : String,
    val author : String
)