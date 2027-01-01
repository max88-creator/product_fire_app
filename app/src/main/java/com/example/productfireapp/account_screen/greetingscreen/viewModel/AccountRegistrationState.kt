package com.example.productfireapp.account_screen.greetingscreen.viewModel

import com.example.productfireapp.account_screen.repository.AccountRepository
import com.example.productfireapp.domain.models.Account
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccountRegistrationState @Inject constructor(
    private val repository: AccountRepository
) {
    private val _userName = MutableStateFlow("")
    val userName = _userName.asStateFlow()
    private val _userLastName = MutableStateFlow("")
    val userLastName = _userLastName.asStateFlow()

    fun updateUserName(newName: String) {
        _userName.value = newName
    }

    fun updateUserLastName(newLastName: String) {
        _userLastName.value = newLastName
    }

    suspend fun addAccount() {
        if (userName.value.isNotBlank() &&
            userLastName.value.isNotBlank()
        ) {
            repository.insertAccount(
                item = Account(
                    name = userName.value,
                    lastName = userLastName.value,
                )
            )
        } else {
            return
        }
    }
}

