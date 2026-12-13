package com.example.productfireapp.presentation.screens.shipping_adress.view_model

sealed interface ShippingAddressUiEvent {
    data class ShowSnackBar(
        val message: String, val field: ShippingAddressField
    ) : ShippingAddressUiEvent
    object OnDefaultCard: ShippingAddressUiEvent
    object OnQuestionScreen: ShippingAddressUiEvent
    object OnAddressSaved: ShippingAddressUiEvent
    object OnAddressAlreadyExists: ShippingAddressUiEvent
    object OnAddressSaveFailed: ShippingAddressUiEvent
}
