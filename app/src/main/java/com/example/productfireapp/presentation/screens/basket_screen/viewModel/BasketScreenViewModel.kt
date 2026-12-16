package com.example.productfireapp.presentation.screens.basket_screen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.CheckoutState
import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepository
import com.example.productfireapp.presentation.screens.home_screen.repository.VegetableRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BasketScreenViewModel @Inject constructor(
    private val vegetableRepository: VegetableRepository,
    private val basketItemRepository: BasketItemRepository,
    private val checkoutState: CheckoutState
) : ViewModel() {
    val basketItemState = basketItemRepository.getAllItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(3000),
            initialValue = emptyList()
        )

    fun delete(id: Int) {
        viewModelScope.launch {
            vegetableRepository.removeFromBasket(id)
        }
    }
    val totalPrice = checkoutState.totalPrice

    val shippingCharges = checkoutState.shippingCharges
}

