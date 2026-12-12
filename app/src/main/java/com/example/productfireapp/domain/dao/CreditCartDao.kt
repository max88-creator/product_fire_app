package com.example.productfireapp.domain.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.productfireapp.domain.models.CreditCart
import kotlinx.coroutines.flow.Flow

@Dao
interface CreditCartDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCart(item: CreditCart): Long

    @Delete
    suspend fun deleteCart(item: CreditCart): Int

    @Query("SELECT * FROM credit_cart")
    fun observeCarts(): Flow<List<CreditCart>>

    @Query("SELECT COUNT(*) FROM credit_cart")
    suspend fun getCartsCount(): Int

    @Query("SELECT * FROM credit_cart WHERE isDefault = 1")
    suspend fun getDefaultCart(): CreditCart?

    @Query("UPDATE credit_cart SET isDefault = 0")
    suspend fun resetDefault(): Int

    @Query("UPDATE credit_cart SET isDefault = 1 WHERE id = :cartId")
    suspend fun setDefault(cartId: Int): Int

    @Query(
        "SELECT EXISTS(" +
                "SELECT 1 FROM credit_cart " +
                "WHERE number = :number" +
                " AND monthYear = :monthYear)"
    )
    suspend fun checkMonthYear(number: String, monthYear: String): Boolean

    @Query("SELECT * FROM credit_cart WHERE id = :id")
    suspend fun getCardById(id: Int): CreditCart?

    @Transaction
    suspend fun updateDefault(cartId: Int): Boolean {
        if (getCardById(cartId) != null) {
            resetDefault()
            return setDefault(cartId) != 0
        } else {
            return false
        }
    }
}

