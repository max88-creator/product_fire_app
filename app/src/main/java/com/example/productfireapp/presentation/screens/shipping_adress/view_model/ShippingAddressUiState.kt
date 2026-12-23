package com.example.productfireapp.presentation.screens.shipping_adress.view_model

import com.example.productfireapp.domain.models.Country

data class ShippingAddressUiState(
    val nameText: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val address: String = "",
    val zipCode: String = "",
    val city: String = "",
    val isClickEnable: Boolean = false,
    val isSaveAddressEnabled: Boolean = false,
    val isClicked: Boolean = false,
    val country: Country = Country.RUSSIA,

    val nameHint: String = "Name",
    val isNameHintVisible: Boolean = true,
    val emailHint: String = "Email address",
    val isEmailHintVisible: Boolean = true,
    val phoneHint: String = "Phone Number",
    val isPhoneHintVisible: Boolean = true,
    val addressHint: String = "Address",
    val isAddressHintVisible: Boolean = true,
    val zipCodeHint: String = "Zip code",
    val isZipCodeHintVisible: Boolean = true,
    val cityHint: String = "City",
    val isCityHintVisible: Boolean = true,
    val countryHint: String = "Country",
    val isCountryHintVisible: Boolean = true
)

