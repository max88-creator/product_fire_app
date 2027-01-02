package com.example.productfireapp.account_screen.greetingscreen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GreetingViewModel @Inject constructor(
    private val registrationState: AccountRegistrationState
) : ViewModel() {

    val nameState = registrationState.userName
    val lastnameState = registrationState.userLastName

    fun onEvent(event: GreetingEvents) {
        when (event) {
            is GreetingEvents.OnNameChange -> {
                registrationState.updateUserName(event.name)
            }

            is GreetingEvents.OnLastnameChange -> {
                registrationState.updateUserLastName(event.lastname)
            }
        }
    }

    fun insert() {
        viewModelScope.launch {
            registrationState.addAccount()
        }
    }
}

