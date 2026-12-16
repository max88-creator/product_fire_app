package com.example.productfireapp.presentation.screens.shipping_method.viewModel

sealed class ShippingMethodEvents {
    object Standard: ShippingMethodEvents()
    object NextDay: ShippingMethodEvents()
    object Nominated: ShippingMethodEvents()
    object OnNextButtonClick: ShippingMethodEvents()
}

