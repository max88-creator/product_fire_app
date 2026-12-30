package com.example.productfireapp.account_screen.viewModel

import androidx.lifecycle.ViewModel
import com.example.productfireapp.account_screen.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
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


//    val photo = ActivityResultContracts.PickVisualMedia()
//
//    val photoRequest = PickVisualMediaRequest(
//        mediaType = ActivityResultContracts.PickVisualMedia.ImageOnly
//    )


    fun onEvent(event: AccountEvents) {
        when (event) {
            AccountEvents.ChangeAvatarSize -> {
                _state.update { state ->
                    if (state.isBigAvatarSize) {
                        state.copy(
                            isBigAvatarSize = false
                        )
                    } else {
                        state.copy(
                            isBigAvatarSize = true
                        )
                    }
                }
            }

           is AccountEvents.OnChangePhoto -> {
                _state.update { state ->
                    state.copy(
                        imageUri = event.image
                    )
                }
            }
            AccountEvents.OnNavigateClick -> {}
        }
    }
}

