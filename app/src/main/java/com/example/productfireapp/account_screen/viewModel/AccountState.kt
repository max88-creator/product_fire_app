package com.example.productfireapp.account_screen.viewModel

import android.net.Uri

data class AccountState(
    val isBigAvatarSize: Boolean = false,
    val imageUri: Uri? = null
)
