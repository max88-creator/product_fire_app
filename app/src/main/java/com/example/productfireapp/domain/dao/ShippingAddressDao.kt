package com.example.productfireapp.domain.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.productfireapp.domain.models.CreditCart
import com.example.productfireapp.domain.models.ShippingAddress
import kotlinx.coroutines.flow.Flow

@Dao
interface ShippingAddressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAddress(item: ShippingAddress): Long
    @Delete
    suspend fun deleteAddress(item: ShippingAddress): Int

    @Query("SELECT * FROM shipping_address")
    fun observeAddresses(): Flow<List<ShippingAddress>>

    @Query("SELECT COUNT(*) FROM shipping_address")
    suspend fun getAddressCount(): Int

    @Query("SELECT * FROM shipping_address WHERE isDefault = 1")
    suspend fun getDefaultAddress(): ShippingAddress?

    @Query("UPDATE shipping_address SET isDefault = 0")
    suspend fun resetDefault(): Int

    @Query("UPDATE shipping_address SET isDefault = 1 WHERE id = :addressId")
    suspend fun setDefault(addressId: Int): Int

    @Query(
        "SELECT EXISTS(" +
                "SELECT 1 FROM shipping_address " +
                "WHERE address = :address)"
    )
    suspend fun checkAddress(address: String): Boolean

    @Query("SELECT * FROM shipping_address WHERE id = :id")
    suspend fun getAddressById(id: Int): ShippingAddress?

    @Transaction
    suspend fun updateDefault(addressId: Int): Boolean {
        if (getAddressById(addressId) != null) {
            resetDefault()
            return setDefault(addressId) != 0
        } else {
            return false
        }
    }
}

