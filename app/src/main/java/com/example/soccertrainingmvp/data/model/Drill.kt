package com.example.soccertrainingmvp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "drills")
data class Drill(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val durationMin: Int = 10,
    val notes: String = ""
)
