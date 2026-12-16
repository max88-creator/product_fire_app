package com.example.productfireapp.presentation.screens.shipping_method.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.CheckoutState
import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepository
import com.example.productfireapp.domain.repositories.ShippingAddressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShippingMethodViewModel @Inject constructor(
    private val shippingAddressRepository: ShippingAddressRepository,
    private val basketItemRepository: BasketItemRepository,
    private val checkoutState: CheckoutState
) : ViewModel() {

    private val _uiEvents = Channel<ShippingMethodUiEvents>(Channel.BUFFERED)
    val uiEvents = _uiEvents.receiveAsFlow()

    fun onEvent(event: ShippingMethodEvents) {
        when (event) {
            is ShippingMethodEvents.NextDay -> {
                checkoutState.updateShippingCharges(3)
            }

            is ShippingMethodEvents.Nominated -> {
                checkoutState.updateShippingCharges(5)
            }

            is ShippingMethodEvents.Standard -> {
                checkoutState.updateShippingCharges(3)
            }

            is ShippingMethodEvents.OnNextButtonClick -> {
                onShippingAddressClick()
            }
        }
    }

    fun onShippingAddressClick() {
        viewModelScope.launch {
            if (shippingAddressRepository.getDefaultAddress() != null) {
                _uiEvents.send(
                    ShippingMethodUiEvents.OnDefaultCard
                )
            } else {
                _uiEvents.send(
                    ShippingMethodUiEvents.OnQuestionScreen
                )
            }
        }
    }
}