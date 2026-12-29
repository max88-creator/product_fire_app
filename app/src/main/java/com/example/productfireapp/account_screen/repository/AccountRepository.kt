package com.example.productfireapp.account_screen.repository

import com.example.productfireapp.domain.models.Account
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    suspend fun insertAccount(item: Account): Long
    suspend fun deleteAccount(id: Int): Int
    suspend fun updateAccount(item: Account): Int
    fun observeAccount(): Flow<List<Account>>
    suspend fun getAccountById(id: Int): Account?
}

