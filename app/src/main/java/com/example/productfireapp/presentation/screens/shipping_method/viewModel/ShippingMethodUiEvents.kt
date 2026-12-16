package com.example.productfireapp.presentation.screens.shipping_method.viewModel

import androidx.compose.runtime.MutableState

interface ShippingMethodUiEvents {
    object OnDefaultAddress : ShippingMethodUiEvents
    object OnNewAddressScreen : ShippingMethodUiEvents
    // object OnQuestionScreen: ShippingMethodUiEvents
    object OnHomeScreen : ShippingMethodUiEvents
}

