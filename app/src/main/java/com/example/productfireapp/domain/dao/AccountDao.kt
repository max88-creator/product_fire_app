package com.example.productfireapp.domain.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.productfireapp.domain.models.Account
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccount(item: Account): Long
    @Query("DELETE FROM account WHERE id = :id")
    suspend fun deleteAccount(id: Int): Int
    @Update
    suspend fun updateAccount(item: Account): Int
    @Query("SELECT * FROM account")
    fun observeAccount(): Flow<List<Account>>
    @Query("SELECT * FROM account WHERE id = :id")
    suspend fun getAccountById(id: Int): Account?
}
