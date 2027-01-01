package com.example.productfireapp.account_screen.greetingscreen.viewModel

sealed class GreetingEvents {
    data class OnNameChange(val name: String): GreetingEvents()
    data class OnLastnameChange(val lastname: String): GreetingEvents()
}
