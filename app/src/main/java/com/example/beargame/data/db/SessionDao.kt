// data/db/SessionDao.kt
package com.example.beargame.data.db

import androidx.room.*
import com.example.beargame.data.GameSession

@Dao
interface SessionDao {

    @Insert
    suspend fun insert(session: GameSession): Long

    @Query("SELECT * FROM sessions WHERE userId = :userId ORDER BY timestamp DESC")
    suspend fun getSessionsForUser(userId: Long): List<GameSession>

    @Query("""
        SELECT level, COUNT(*) as count, SUM(coinsCollected) as totalCoins
        FROM sessions
        WHERE userId = :userId AND success = 1
        GROUP BY level
    """)
    suspend fun summaryByLevel(userId: Long): List<LevelSummary>
}

data class LevelSummary(
    val level: Int,
    val count: Int,
    val totalCoins: Int
)
