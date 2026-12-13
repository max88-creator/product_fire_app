package com.example.productfireapp.presentation.screens.shipping_adress.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.domain.models.ShippingAddress
import com.example.productfireapp.domain.repositories.CreditCartRepository
import com.example.productfireapp.domain.repositories.ShippingAddressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.emptyList

@HiltViewModel
class ShippingAddressViewModel @Inject constructor(
    private val repository: ShippingAddressRepository,
    private val cardRepository: CreditCartRepository
) : ViewModel() {


    private val _state = MutableStateFlow(
        ShippingAddressUiState()
    )

    private val _shippingEvents = Channel<ShippingAddressUiEvent>(Channel.BUFFERED)
    val shippingUiEvent = _shippingEvents.receiveAsFlow()
    val shippingAddressUiState = _state.asStateFlow()

    val addressesList = repository.observeAddress()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertAddress(item: ShippingAddress) {
        viewModelScope.launch {
            val current = _state.value
            when {
                current.nameText.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The name field is empty. Please input the name",
                            field = ShippingAddressField.NAME
                        )
                    )
                }
                current.email.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The email field is empty. Please input the name",
                            field = ShippingAddressField.EMAIL
                        )
                    )
                }
                current.phoneNumber.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The phone number field is empty. Please input the name",
                            field = ShippingAddressField.PHONE
                        )
                    )
                }
                current.address.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The address field is empty. Please input the name",
                            field = ShippingAddressField.ADDRESS
                        )
                    )
                }
                current.city.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The email field is empty. Please input the name",
                            field = ShippingAddressField.CITY
                        )
                    )
                }
                else -> {
                    val result = repository.insertAddress(item)
                    if (result) {
                        _shippingEvents.send(
                            ShippingAddressUiEvent.OnAddressSaved
                        )
                    } else {
                        _shippingEvents.send(
                            ShippingAddressUiEvent.OnAddressAlreadyExists
                        )
                    }
                }
            }
        }
    }

    fun deleteAddress(item: ShippingAddress) {
        viewModelScope.launch {
            repository.deleteAddress(item)
        }
    }


    fun onEvent(event: ShippingAddressEvent) {
        when (event) {
            is ShippingAddressEvent.OnNameTextChange -> {
                _state.update { state ->
                    state.copy(
                        nameText = event.name
                    )
                }
            }

            is ShippingAddressEvent.OnEmailTextChange -> {
                _state.update { state ->
                    state.copy(
                        email = event.value
                    )
                }
            }

            is ShippingAddressEvent.OnPhoneNumberTextChange -> {
                _state.update { state ->
                    state.copy(
                        phoneNumber = event.number
                    )
                }
            }

            is ShippingAddressEvent.OnAddressTextChange -> {
                _state.update { state ->
                    state.copy(
                        address = event.address
                    )
                }
            }

            is ShippingAddressEvent.OnZipCodeTextChange -> {
                _state.update { state ->
                    state.copy(
                        zipCode = event.value
                    )
                }
            }

            is ShippingAddressEvent.OnCityTextChange -> {
                _state.update { state ->
                    state.copy(
                        city = event.value
                    )
                }
            }

            is ShippingAddressEvent.ChoseCountry -> {
                _state.update { state ->
                    state.copy(
                        country = event.country
                    )
                }
            }
        }
    }

     fun onPaymentMethodClick() {
        viewModelScope.launch {
            if (cardRepository.getDefaultCart() != null) {
                _shippingEvents.send(
                    ShippingAddressUiEvent.OnDefaultCard
                )
            } else {
                _shippingEvents.send(
                    ShippingAddressUiEvent.OnQuestionScreen
                )
            }
        }
    }
}





