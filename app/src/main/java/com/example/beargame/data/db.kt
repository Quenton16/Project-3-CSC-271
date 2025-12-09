// data/db/UserDao.kt
package com.example.beargame.data.db

import androidx.room.*
import com.example.beargame.data.Role
import com.example.beargame.data.User

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(user: User): Long

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE role = :role")
    suspend fun getUsersByRole(role: Role): List<User>

    @Query("SELECT * FROM users WHERE parentId = :parentId")
    suspend fun getChildrenOfParent(parentId: Long): List<User>
}
