package com.example.productfireapp.domain.repositories

import com.example.productfireapp.domain.models.CreditCart
import com.example.productfireapp.domain.models.ShippingAddress
import kotlinx.coroutines.flow.Flow

interface ShippingAddressRepository {
    suspend fun insertAddress(item: ShippingAddress): Boolean
    suspend fun deleteAddress(item: ShippingAddress): Boolean
    fun observeAddresses(): Flow<List<ShippingAddress>>
    suspend fun updateDefault(addressId: Int): Boolean
    suspend fun getDefaultAddress(): ShippingAddress?
}

