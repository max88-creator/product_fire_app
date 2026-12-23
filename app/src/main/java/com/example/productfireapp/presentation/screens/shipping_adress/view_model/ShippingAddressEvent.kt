package com.example.productfireapp.presentation.screens.shipping_adress.view_model

import androidx.compose.ui.focus.FocusState
import com.example.productfireapp.domain.models.Country

sealed class ShippingAddressEvent {
    data class OnNameTextChange(val name: String): ShippingAddressEvent()
    data class ChangeNameFocus(val nameFocus: FocusState): ShippingAddressEvent()
    data class OnEmailTextChange(val value: String): ShippingAddressEvent()
    data class ChangeEmailFocus(val emailFocus: FocusState): ShippingAddressEvent()

    data class OnPhoneNumberTextChange(val number: String): ShippingAddressEvent()
    data class ChangePhoneFocus(val phoneFocus: FocusState): ShippingAddressEvent()

    data class OnAddressTextChange(val address: String): ShippingAddressEvent()
    data class ChangeAddressFocus(val addressFocus: FocusState): ShippingAddressEvent()

    data class OnZipCodeTextChange(val value: String): ShippingAddressEvent()
    data class ChangeZipCodeFocus(val zipCodeFocus: FocusState): ShippingAddressEvent()

    data class OnCityTextChange(val value: String): ShippingAddressEvent()
    data class ChangeCityFocus(val cityFocus: FocusState): ShippingAddressEvent()

    data class ChoseCountry(val country: Country): ShippingAddressEvent()
    data class ChangeCountryFocus(val countryFocus: FocusState): ShippingAddressEvent()
}

