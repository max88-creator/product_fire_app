package com.example.productfireapp.account_screen.viewModel

import android.net.Uri

sealed class AccountEvents {
    data class OnChangePhoto(val image: Uri?): AccountEvents()
    object ChangeAvatarSize: AccountEvents()
    object OnDescriptionNavigate: AccountEvents()
    object OnOrdersNavigate: AccountEvents()
    object OnFavoritesNavigate: AccountEvents()
    object OnAddressesNavigate: AccountEvents()
    object OnCardsNavigate: AccountEvents()
    object OnTransactionsNavigate: AccountEvents()
    object OnNotificationsNavigate: AccountEvents()
}

