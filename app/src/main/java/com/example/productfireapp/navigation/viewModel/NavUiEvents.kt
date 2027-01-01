package com.example.productfireapp.navigation.viewModel

sealed interface NavUiEvents {
    object OnGreetingScreenNavigate: NavUiEvents
    object OnAccountScreenNavigate: NavUiEvents
}