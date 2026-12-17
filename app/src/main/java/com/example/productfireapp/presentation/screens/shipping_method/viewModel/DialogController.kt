package com.example.productfireapp.presentation.screens.shipping_method.viewModel

import androidx.compose.runtime.MutableState

interface DialogController {
    val openDialog: MutableState<Boolean>
    val dialogTitle: MutableState<String>
}

