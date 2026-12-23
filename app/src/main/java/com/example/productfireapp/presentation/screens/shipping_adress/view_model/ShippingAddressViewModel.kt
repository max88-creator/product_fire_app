package com.example.productfireapp.presentation.screens.shipping_adress.view_model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.domain.models.ShippingAddress
import com.example.productfireapp.domain.repositories.CreditCartRepository
import com.example.productfireapp.domain.repositories.ShippingAddressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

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
                    _state.update { state ->
                        state.copy(
                            isClicked = false
                        )
                    }
                }

                current.email.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The email field is empty. Please input the email",
                            field = ShippingAddressField.EMAIL
                        )
                    )
                    _state.update { state ->
                        state.copy(
                            isClicked = false
                        )
                    }
                }

                current.phoneNumber.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The phone number field is empty. " +
                                    "Please input the phone number",
                            field = ShippingAddressField.PHONE
                        )
                    )
                    _state.update { state ->
                        state.copy(
                            isClicked = false
                        )
                    }
                }

                current.address.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The address field is empty. Please input the address",
                            field = ShippingAddressField.ADDRESS
                        )
                    )
                    _state.update { state ->
                        state.copy(
                            isClicked = false
                        )
                    }
                }

                current.city.isBlank() -> {
                    _shippingEvents.send(
                        ShippingAddressUiEvent.ShowSnackBar(
                            message = "The city field is empty. Please input the city",
                            field = ShippingAddressField.CITY
                        )
                    )
                    _state.update { state ->
                        state.copy(
                            isClicked = false
                        )
                    }
                }

                else -> {
                    val isSaved = repository.insertAddress(item)

                    if (isSaved) {
                        _shippingEvents.send(
                            ShippingAddressUiEvent.SimpleSnackBar(
                                message = "Address was saved"
                            )
                        )
                        _state.update { state ->
                            state.copy(
                                nameText = "",
                                address = "",
                                email = "",
                                phoneNumber = "",
                                zipCode = "",
                                city = "",
                            )
                        }
                    } else {
                        _state.update { state ->
                            state.copy(isClicked = false)
                        }
                        _shippingEvents.send(
                            ShippingAddressUiEvent.SimpleSnackBar(
                                message = "Some fields are empty. Address could not be saved"
                            )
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
                checkAddressFields()
            }

            is ShippingAddressEvent.ChangeNameFocus -> {
                _state.update { state ->
                    state.copy(
                        isNameHintVisible = !event.nameFocus.isFocused &&
                                _state.value.nameText.isNotBlank()
                    )
                }
            }

            is ShippingAddressEvent.OnEmailTextChange -> {
                _state.update { state ->
                    state.copy(
                        email = event.value
                    )
                }
                checkAddressFields()
            }

            is ShippingAddressEvent.ChangeEmailFocus -> {
                _state.update { state ->
                    state.copy(
                        isEmailHintVisible = !event.emailFocus.isFocused &&
                                _state.value.email.isNotBlank()
                    )
                }
            }

            is ShippingAddressEvent.OnPhoneNumberTextChange -> {
                _state.update { state ->
                    state.copy(
                        phoneNumber = event.number
                    )
                }
                checkAddressFields()
            }

            is ShippingAddressEvent.ChangePhoneFocus -> {
                _state.update { state ->
                    state.copy(
                        isPhoneHintVisible = !event.phoneFocus.isFocused &&
                                _state.value.phoneNumber.isNotBlank()
                    )
                }
            }

            is ShippingAddressEvent.OnAddressTextChange -> {
                _state.update { state ->
                    state.copy(
                        address = event.address
                    )
                }
                checkAddressFields()
            }

            is ShippingAddressEvent.ChangeAddressFocus -> {
                _state.update { state ->
                    state.copy(
                        isAddressHintVisible = !event.addressFocus.isFocused &&
                                _state.value.address.isNotBlank()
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

            is ShippingAddressEvent.ChangeZipCodeFocus -> {
                _state.update { state ->
                    state.copy(
                        isAddressHintVisible = !event.zipCodeFocus.isFocused &&
                                _state.value.zipCode.isNotBlank()
                    )
                }
            }

            is ShippingAddressEvent.OnCityTextChange -> {
                _state.update { state ->
                    state.copy(
                        city = event.value
                    )
                }
                checkAddressFields()
            }

            is ShippingAddressEvent.ChangeCityFocus -> {
                _state.update { state ->
                    state.copy(
                        isAddressHintVisible = !event.cityFocus.isFocused &&
                                _state.value.city.isNotBlank()
                    )
                }
            }

            is ShippingAddressEvent.ChangeCountryFocus -> {
                _state.update { state ->
                    state.copy(
                        isAddressHintVisible = !event.countryFocus.isFocused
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

    fun onSwitchEvent(event: SwitchEvent) {
        when (event) {
            SwitchEvent.OnSave -> {
                _state.update { state ->
                    state.copy(
                        isClicked = true
                    )
                }
                insertAddress(
                    item = ShippingAddress(
                        name = _state.value.nameText,
                        email = _state.value.email,
                        phoneNumber = _state.value.phoneNumber,
                        address = _state.value.address,
                        zipCode = _state.value.zipCode,
                        city = _state.value.city,
                        country = _state.value.country
                    )
                )
            }
        }
    }


    fun onPaymentMethodClick() {
//        viewModelScope.launch {
//            if (_state.value.isClicked) {
//                if (cardRepository.getDefaultCart() != null) {
//                    _shippingEvents.send(
//                        ShippingAddressUiEvent.OnDefaultCard
//                    )
//                    _state.update { state ->
//                        state.copy(
//                            isSaveAddressEnabled = false,
//                            isClicked = false
//                        )
//                    }
//                    Log.d("CheckNav", "Mooved on defaultScreen")
//                } else {
//                    _shippingEvents.send(
//                        ShippingAddressUiEvent.OnQuestionScreen
//                    )
//                    _state.update { state ->
//                        state.copy(
//                            isSaveAddressEnabled = false,
//                            isClicked = false
//                        )
//                    }
//                    Log.d("CheckNav", "Mooved on QuestionScreen")
//                }
//            } else {
//                _shippingEvents.send(
//                    ShippingAddressUiEvent.SimpleSnackBar(
//                        "The current address hasn't been saved yet"
//                    )
//                )
//            }
//        }
        viewModelScope.launch {
            _shippingEvents.send(
                ShippingAddressUiEvent.OnQuestionScreen
            )
            _state.update { state ->
                state.copy(
                    isSaveAddressEnabled = false,
                    isClicked = false
                )
            }
        }
    }

    private fun checkAddressFields() {
        val current = _state.value
        val isValid = current.nameText.isNotBlank() && current.email.isNotBlank() &&
                current.phoneNumber.isNotBlank() && current.address.isNotBlank() &&
                current.city.isNotBlank()
        _state.update { state ->
            state.copy(
                isSaveAddressEnabled = isValid
            )
        }
    }
}





