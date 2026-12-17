package com.example.productfireapp.presentation.screens.shipping_method.viewModel

sealed class MethodDialogEvent {
    object OnNewAddressScreen: MethodDialogEvent()
    object OnCancelOrder: MethodDialogEvent()
}

