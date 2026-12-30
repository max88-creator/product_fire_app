package com.example.productfireapp.account_screen.viewModel

sealed interface AccountUiEvents {
    object OnDescriptionNavigate: AccountUiEvents
    object OnOrdersNavigate: AccountUiEvents
    object OnFavoritesNavigate: AccountUiEvents
    object OnAddressesNavigate: AccountUiEvents
    object OnCardsNavigate: AccountUiEvents
    object OnTransactionsNavigate: AccountUiEvents
    object OnNotificationsNavigate: AccountUiEvents
}
