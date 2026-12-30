package com.example.productfireapp.account_screen.viewModel

import android.net.Uri

sealed class AccountEvents {
    data class OnChangePhoto(val image: Uri?): AccountEvents()
    object ChangeAvatarSize: AccountEvents()
    object OnNavigateClick: AccountEvents()
}

