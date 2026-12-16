package com.example.productfireapp.presentation.screens.home_screen.repository

import com.example.productfireapp.domain.models.Vegetable
import kotlinx.coroutines.flow.Flow

interface VegetableRepository {
    suspend fun getVegetableCount(): Int
    suspend fun insertVegetableList(items: List<Vegetable>)
    suspend fun addToBasket(id: Int)
    suspend fun incrementBasketItem(id: Int)
    suspend fun decrementBasketItem(id: Int)
    suspend fun removeFromBasket(id: Int)
    fun getAllVegetable(): Flow<List<Vegetable>>
}

