package com.example.productfireapp

import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CheckoutState @Inject constructor(
    basketItemRepository: BasketItemRepository
) {

    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    val itemsState = basketItemRepository.getAllItems()
        .map { items ->
            items.sumOf { it.coast * it.count }
        }
        .stateIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(3000),
            initialValue = 0.0
        )
    private val _shippingCharges = MutableStateFlow(3)

    val shippingCharges = _shippingCharges.asStateFlow()

    val totalPrice = combine(
        itemsState, shippingCharges
    ) { items, shipping ->
        items + shipping.toDouble()
    }
        .stateIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(3000),
            initialValue = 0.0
        )

    fun updateShippingCharges(newValue: Int) {
       _shippingCharges.value = newValue
    }
}

