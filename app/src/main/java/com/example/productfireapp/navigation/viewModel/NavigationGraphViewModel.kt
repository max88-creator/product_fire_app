package com.example.productfireapp.navigation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.account_screen.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NavigationGraphViewModel @Inject constructor(
    private val repository: AccountRepository
): ViewModel() {

    private val _uiEvents = Channel<NavUiEvents>(Channel.BUFFERED)
    val uiEvents = _uiEvents.receiveAsFlow()
    fun checkExistAccount() {
        viewModelScope.launch {
            val accounts = repository.observeAccount().first()
            val exists = accounts.isNotEmpty()
            if (exists) {
                _uiEvents.send(
                    NavUiEvents.OnAccountScreenNavigate
                )
            } else {
                _uiEvents.send(
                    NavUiEvents.OnGreetingScreenNavigate
                )
            }
        }
    }
}

