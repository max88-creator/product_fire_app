package com.example.productfireapp.data.repositories

import androidx.room.withTransaction
import com.example.productfireapp.data.db.MainDb
import com.example.productfireapp.domain.dao.ShippingAddressDao
import com.example.productfireapp.domain.models.ShippingAddress
import com.example.productfireapp.domain.repositories.ShippingAddressRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ShippingAddressRepositoryImpl @Inject constructor(
    private val dao: ShippingAddressDao,
    private val db: MainDb
) : ShippingAddressRepository {
    override suspend fun insertAddress(item: ShippingAddress): Boolean {
        return db.withTransaction {
            val count = dao.getAddressCount()
            if (!dao.checkAddress(
                    address = item.address
                )
            ) {
                val newAddress = item.copy(
                    isDefault = count == 0
                )
                return@withTransaction dao.insertAddress(newAddress) != -1L
            }
            return@withTransaction false
        }
    }

    override suspend fun deleteAddress(item: ShippingAddress): Boolean {
        return db.withTransaction {
            val count = dao.getAddressCount()
            when {
                item.isDefault && count == 1 -> {
                    return@withTransaction dao.deleteAddress(item) > 0
                }

                !item.isDefault -> {
                    return@withTransaction dao.deleteAddress(item) > 0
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

    override fun observeAddress(): Flow<List<ShippingAddress>> {
        return dao.observeAddresses()
    }
    override suspend fun updateDefault(addressId: Int): Boolean {
        return dao.updateDefault(addressId)
    }
    override suspend fun getDefaultAddress(): ShippingAddress? {
        return dao.getDefaultAddress()
    }
}

