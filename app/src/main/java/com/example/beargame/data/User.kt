// data/User.kt
package com.example.beargame.data

import androidx.room.*

enum class Role { PARENT, CHILD }

@Entity(
    tableName = "users",
    indices = [Index("email", unique = true)],
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["parentId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class User(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val email: String,
    val password: String,       // for assignment plain text is fine, but note this is not secure
    val role: Role,
    val parentId: Long? = null  // null for parents, set for kids
)
