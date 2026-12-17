package com.example.productfireapp.domain.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.productfireapp.domain.models.BasketItem
import com.example.productfireapp.domain.models.Vegetable
import kotlinx.coroutines.flow.Flow

@Dao
interface BasketItemDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBasketItem(item: BasketItem)

    @Query("DELETE FROM basket_item WHERE id = :id")
    suspend fun delete(id: Int): Int

    @Query(
        "SELECT vegetable.* FROM " +
                "vegetable INNER JOIN basket_item ON" +
                " vegetable.id = basket_item.id"
    )
    fun getAllItems(): Flow<List<Vegetable>>

    @Query("SELECT EXISTS(SELECT 1 FROM basket_item WHERE id = :id)")
    suspend fun isBasketItem(id: Int): Boolean

    @Query("UPDATE vegetable SET count = 0 WHERE id IN (SELECT id FROM basket_item)")
    suspend fun resetVegCount()

    @Query("DELETE FROM basket_item")
    suspend fun resetBasket()

    @Transaction
    suspend fun resetChosenItems() {
        resetVegCount()
        resetBasket()
    }
}


