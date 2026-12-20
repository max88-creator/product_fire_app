package com.example.productfireapp.presentation.screens.shipping_adress.view_model

sealed interface ShippingAddressUiEvent {
    data class ShowSnackBar(
        val message: String, val field: ShippingAddressField
    ) : ShippingAddressUiEvent
    data class SimpleSnackBar(val message: String): ShippingAddressUiEvent
    object OnDefaultCard: ShippingAddressUiEvent
    object OnQuestionScreen: ShippingAddressUiEvent
}
