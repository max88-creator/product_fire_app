package com.example.productfireapp.domain.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "account")
data class Account(
    @PrimaryKey
    val id: Int? = null,
    val name: String,
    val lastName: String,
    val avatar: String?,
    val description: String?
)
