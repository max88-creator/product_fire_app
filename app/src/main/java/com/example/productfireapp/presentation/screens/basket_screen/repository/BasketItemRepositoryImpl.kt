package com.example.productfireapp.presentation.screens.basket_screen.repository

import com.example.productfireapp.domain.dao.BasketItemDao
import com.example.productfireapp.domain.models.BasketItem
import com.example.productfireapp.domain.models.Vegetable
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BasketItemRepositoryImpl @Inject constructor(
    private val dao: BasketItemDao
) : BasketItemRepository {
    override suspend fun insertBasketItem(item: BasketItem) {
        dao.insertBasketItem(item)
    }
    override suspend fun delete(id: Int): Int {
        return dao.delete(id)
    }
    override fun getAllItems(): Flow<List<Vegetable>> {
        return dao.getAllItems()
    }
    override suspend fun isBasketItem(id: Int): Boolean {
        return dao.isBasketItem(id)
    }

    override suspend fun resetChosenItems() {
        dao.resetChosenItems()
    }


//    override suspend fun updateTotalPrice(
//        currentPrice: Double,
//        newItem: Double
//    ): Double {
//        return currentPrice + newItem
//    }
}

