package com.example.productfireapp.presentation.screens.shipping_adress.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.productfireapp.R
import com.example.productfireapp.domain.models.Country
import com.example.productfireapp.domain.models.ShippingAddress
import com.example.productfireapp.domain.models.displayName
import com.example.productfireapp.presentation.screens.shipping_adress.view_model.ShippingAddressEvent
import com.example.productfireapp.presentation.screens.shipping_adress.view_model.ShippingAddressField
import com.example.productfireapp.presentation.screens.shipping_adress.view_model.ShippingAddressUiEvent
import com.example.productfireapp.presentation.screens.shipping_adress.view_model.ShippingAddressViewModel
import com.example.productfireapp.presentation.screens.shipping_adress.view_model.SwitchEvent
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.CustomGray
import kotlinx.coroutines.launch

@Composable
fun NewAddressScreen(
    shippingAddressViewModel: ShippingAddressViewModel = hiltViewModel(),
    onDefaultCardScreen: () -> Unit,
    onQuestionScreen: () -> Unit,
    backToShippingMethodScreenClick: () -> Unit
) {
    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()

    val nameFocusRequester = remember { FocusRequester() }
    val emailFocusRequester = remember { FocusRequester() }
    val phoneFocusRequester = remember { FocusRequester() }
    val addressFocusRequester = remember { FocusRequester() }
    val cityFocusRequester = remember { FocusRequester() }

    val nameBringRequester = remember { BringIntoViewRequester() }
    val emailBringRequester = remember { BringIntoViewRequester() }
    val addressBringRequester = remember { BringIntoViewRequester() }
    val phoneNumberBringRequester = remember { BringIntoViewRequester() }
    val zipcodeBringRequester = remember { BringIntoViewRequester() }
    val cityBringRequester = remember { BringIntoViewRequester() }
    val countryBringRequester = remember { BringIntoViewRequester() }

    val state = shippingAddressViewModel.shippingAddressUiState.collectAsStateWithLifecycle()
    val item = state.value

    var expanded by remember { mutableStateOf(false) }

    val fontSize = 12
    val letterSpacing = fontSize * 0.03f

    LaunchedEffect(true) {
        shippingAddressViewModel.shippingUiEvent.collect { event ->
            when (event) {
                is ShippingAddressUiEvent.ShowSnackBar -> {
                    val result = snackbarHostState.showSnackbar(
                        message = event.message,
                        actionLabel = "Fix",
                        withDismissAction = true
                    )
                    if (result == SnackbarResult.ActionPerformed) {
                        when (event.field) {
                            ShippingAddressField.NAME -> {
                                nameFocusRequester.requestFocus()
                            }

                            ShippingAddressField.EMAIL -> {
                                emailFocusRequester.requestFocus()
                            }

                            ShippingAddressField.PHONE -> {
                                phoneFocusRequester.requestFocus()
                            }

                            ShippingAddressField.ADDRESS -> {
                                addressFocusRequester.requestFocus()
                            }

                            ShippingAddressField.CITY -> {
                                cityFocusRequester.requestFocus()
                            }
                        }
                    }
                }

                is ShippingAddressUiEvent.OnDefaultCard -> {
                    onDefaultCardScreen()
                }

                is ShippingAddressUiEvent.OnQuestionScreen -> {
                    onQuestionScreen()
                }

                is ShippingAddressUiEvent.SimpleSnackBar -> {
                    snackbarHostState.showSnackbar(
                        message = event.message
                    )
                }
            }
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            ShippingAddressTopBar(
                backToShippingMethodScreenClick = {
                    backToShippingMethodScreenClick()
                }
            )
        },
        bottomBar = {
            ShippingAddressBottomBar(
                onPaymentMethodClick = {
                    shippingAddressViewModel.onPaymentMethodClick()
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .padding(paddingValues)

                .verticalScroll(rememberScrollState())
                .background(color = CustomGray.copy(alpha = 0.1f))
        ) {
            Spacer(modifier = Modifier.height(22.dp))
            Box(
                modifier = Modifier
                    .padding(horizontal = 59.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.address_wizard),
                    contentDescription = null,
                    modifier = Modifier
                        .width(297.dp)
                        .height(61.dp)
                )
            }
            Spacer(modifier = Modifier.height(35.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 17.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                ShippingAddressTextField(
                    leadingIcon = R.drawable.ic_name,
                    value = item.nameText,
                    label = item.nameHint,
                    iconModifier = Modifier.size(24.dp),
                    modifier = Modifier
                        .focusRequester(nameFocusRequester)
                        .bringIntoViewRequester(nameBringRequester)
                        .onFocusChanged(
                            onFocusChanged = {
                                if (it.isFocused) {
                                    scope.launch {
                                        nameBringRequester.bringIntoView()
                                    }
                                }
                            }
                        ),
                    isHintVisible = item.isNameHintVisible,
                    onValueChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.OnNameTextChange(
                                name = it
                            )
                        )
                    },
                    onFocusChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.ChangeNameFocus(it)
                        )
                    }
                )
                ShippingAddressTextField(
                    leadingIcon = R.drawable.ic_email,
                    value = item.email,
                    label = item.emailHint,
                    iconModifier = Modifier
                        .width(23.dp)
                        .height(18.dp),
                    modifier = Modifier
                        .focusRequester(emailFocusRequester)
                        .bringIntoViewRequester(emailBringRequester)
                        .onFocusChanged(
                            onFocusChanged = {
                                if (it.isFocused) {
                                    scope.launch {
                                        emailBringRequester.bringIntoView()
                                    }
                                }
                            }
                        ),
                    isHintVisible = item.isEmailHintVisible,
                    onValueChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.OnEmailTextChange(
                                value = it
                            )
                        )
                    },
                    onFocusChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.ChangeEmailFocus(it)
                        )
                    }
                )
                ShippingAddressTextField(
                    leadingIcon = R.drawable.ic_telephone,
                    value = item.phoneNumber,
                    label = item.phoneHint,
                    iconModifier = Modifier
                        .size(23.dp),
                    modifier = Modifier
                        .focusRequester(phoneFocusRequester)
                        .bringIntoViewRequester(phoneNumberBringRequester)
                        .onFocusChanged(
                            onFocusChanged = {
                                if (it.isFocused) {
                                    scope.launch {
                                        phoneNumberBringRequester.bringIntoView()
                                    }
                                }
                            }
                        ),
                    isHintVisible = item.isPhoneHintVisible,
                    onValueChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.OnPhoneNumberTextChange(
                                number = it
                            )
                        )
                    },
                    onFocusChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.ChangePhoneFocus(it)
                        )
                    }
                )
                ShippingAddressTextField(
                    leadingIcon = R.drawable.ic_address,
                    value = item.address,
                    label = item.addressHint,
                    iconModifier = Modifier
                        .width(20.dp)
                        .height(26.dp),
                    modifier = Modifier
                        .focusRequester(addressFocusRequester)
                        .bringIntoViewRequester(addressBringRequester)
                        .onFocusChanged(
                            onFocusChanged = {
                                if (it.isFocused) {
                                    scope.launch {
                                        addressBringRequester.bringIntoView()
                                    }
                                }
                            }
                        ),
                    isHintVisible = item.isAddressHintVisible,
                    onValueChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.OnAddressTextChange(
                                address = it
                            )
                        )
                    },
                    onFocusChange = {
                        shippingAddressViewModel.onEvent(
                        ShippingAddressEvent.ChangeAddressFocus(it)
                        )
                    }
                )
                ShippingAddressTextField(
                    leadingIcon = R.drawable.ic_zip_code,
                    value = item.zipCode,
                    label = item.zipCodeHint,
                    iconModifier = Modifier
                        .width(26.dp)
                        .height(18.dp),
                    modifier = Modifier
                        .bringIntoViewRequester(zipcodeBringRequester)
                        .onFocusChanged(
                            onFocusChanged = {
                                if (it.isFocused) {
                                    scope.launch {
                                        zipcodeBringRequester.bringIntoView()
                                    }
                                }
                            }
                        ),
                    isHintVisible = item.isZipCodeHintVisible,
                    onValueChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.OnZipCodeTextChange(
                                value = it
                            )
                        )
                    },
                    onFocusChange = {
                        shippingAddressViewModel.onEvent(
                        ShippingAddressEvent.ChangeZipCodeFocus(it)
                        )
                    }
                )
                ShippingAddressTextField(
                    leadingIcon = R.drawable.ic_city,
                    value = item.city,
                    label = item.cityHint,
                    iconModifier = Modifier
                        .size(24.dp),
                    modifier = Modifier
                        .focusRequester(cityFocusRequester)
                        .bringIntoViewRequester(cityBringRequester)
                        .onFocusChanged(
                            onFocusChanged = {
                                if (it.isFocused) {
                                    scope.launch {
                                        cityBringRequester.bringIntoView()
                                    }
                                }
                            }
                        ),
                    isHintVisible = item.isCityHintVisible,
                    onValueChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.OnCityTextChange(
                                value = it
                            )
                        )
                    },
                    onFocusChange = {
                        shippingAddressViewModel.onEvent(
                            ShippingAddressEvent.ChangeCityFocus(it)
                        )
                    }
                )
                Box(
                    modifier = Modifier
                        .bringIntoViewRequester(countryBringRequester)
                ) {
                    CountryTextField(
                        selectedCountry = item.country,
                        onExpandedClick = { expanded = !expanded }
                    )
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Country.entries.forEach { country ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = country.displayName(),
                                        style = TextStyle(
                                            fontFamily = AppFontFamily,
                                            fontSize = 14.sp
                                        )
                                    )
                                },
                                onClick = {
                                    shippingAddressViewModel.onEvent(
                                        ShippingAddressEvent.ChoseCountry(country)
                                    )
                                    expanded = false
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Row() {
                    ShippingAddressSwitch(
                        isClicked = item.isClicked,
                        onSave = {
                            shippingAddressViewModel.onSwitchEvent(
                                event = SwitchEvent.OnSave
                            )
                        }
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Save this address",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight(500),
                            color = Color.Black,
                            letterSpacing = letterSpacing.sp
                        )
                    )
                }
            }
        }
    }
}


