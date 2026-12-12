package com.example.productfireapp.data.repositories

import androidx.room.withTransaction
import com.example.productfireapp.data.db.MainDb
import com.example.productfireapp.domain.dao.CreditCartDao
import com.example.productfireapp.domain.models.CreditCart
import com.example.productfireapp.domain.repositories.CreditCartRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CreditCartRepositoryImpl @Inject constructor(
    private val dao: CreditCartDao,
    private val db: MainDb
) : CreditCartRepository {
    override suspend fun insertCart(item: CreditCart): Boolean {
        return db.withTransaction {
            val count = dao.getCartsCount()
            if (!dao.checkMonthYear(
                    number = item.number,
                    monthYear = item.monthYear
                )
            ) {
                val newCard = item.copy(
                    isDefault = count == 0
                )
                return@withTransaction dao.insertCart(newCard) != -1L
            }
            return@withTransaction false
        }
    }

    override suspend fun deleteCart(item: CreditCart): Boolean {
        return db.withTransaction {
            val count = dao.getCartsCount()
            when {
                item.isDefault && count == 1 -> {
                    return@withTransaction dao.deleteCart(item) > 0
                }

                !item.isDefault -> {
                    return@withTransaction dao.deleteCart(item) > 0
                }

                item.isDefault && count > 1 -> {
                    return@withTransaction false
                }

                else -> {
                    return@withTransaction false
                }
            }
        }
    }

    override fun observeCarts(): Flow<List<CreditCart>> {
        return dao.observeCarts()
    }

    override suspend fun updateDefault(cartId: Int): Boolean {
       return dao.updateDefault(cartId)
    }

    override suspend fun getDefaultCart(): CreditCart? {
       return dao.getDefaultCart()
    }
}

