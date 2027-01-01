package com.example.productfireapp.account_screen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.account_screen.repository.AccountRepository
import com.example.productfireapp.domain.models.Account
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val repository: AccountRepository
) : ViewModel() {
    private val _state = MutableStateFlow(
        AccountState()
    )
    val state = _state.asStateFlow()

    private val _uiState = Channel<AccountUiEvents>(
        Channel.BUFFERED
    )
    val uiState = _uiState.receiveAsFlow()


    val userName = MutableStateFlow("")
    val userLastName = MutableStateFlow("")
    val userAvatar = _state.value.imageUri
    fun onEvent(event: AccountEvents) {
        when (event) {
            AccountEvents.ChangeAvatarSize -> {
                _state.update { state ->
                    state.copy(
                        isBigAvatarSize = !state.isBigAvatarSize
                    )
                }
            }

            is AccountEvents.OnChangePhoto -> {
                _state.update { state ->
                    state.copy(
                        imageUri = event.image
                    )
                }
            }

            AccountEvents.OnAddressesNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnAddressesNavigate
                    )
                }
            }

            AccountEvents.OnCardsNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnCardsNavigate
                    )
                }
            }

            AccountEvents.OnDescriptionNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnDescriptionNavigate
                    )
                }
            }

            AccountEvents.OnFavoritesNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnFavoritesNavigate
                    )
                }
            }

            AccountEvents.OnNotificationsNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnNotificationsNavigate
                    )
                }
            }

            AccountEvents.OnOrdersNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnOrdersNavigate
                    )
                }
            }

            AccountEvents.OnTransactionsNavigate -> {
                viewModelScope.launch {
                    _uiState.send(
                        AccountUiEvents.OnTransactionsNavigate
                    )
                }
            }
        }
    }
}

