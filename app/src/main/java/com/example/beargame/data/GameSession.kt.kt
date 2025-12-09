// data/GameSession.kt
package com.example.beargame.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sessions")
data class `GameSession.kt`(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val level: Int,
    val game: Int,
    val success: Boolean,
    val coinsCollected: Int,
    val commandsUsed: Int,
    val durationMs: Long,
    val timestamp: Long = System.currentTimeMillis()
)
