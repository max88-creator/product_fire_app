package com.example.productfireapp.presentation.screens.shipping_method

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.productfireapp.R
import com.example.productfireapp.presentation.screens.shipping_method.ui.BottomShippingBar
import com.example.productfireapp.presentation.screens.shipping_method.ui.DeliveryOptionBox
import com.example.productfireapp.presentation.screens.shipping_method.ui.MethodDialog
import com.example.productfireapp.presentation.screens.shipping_method.ui.TopShippingBar
import com.example.productfireapp.presentation.screens.shipping_method.viewModel.MethodDialogEvent
import com.example.productfireapp.presentation.screens.shipping_method.viewModel.ShippingMethodEvents
import com.example.productfireapp.presentation.screens.shipping_method.viewModel.ShippingMethodUiEvents
import com.example.productfireapp.presentation.screens.shipping_method.viewModel.ShippingMethodViewModel
import com.example.productfireapp.ui.theme.BorderColor

@Composable
fun ShippingMethodScreen(
    onHomeScreen: () -> Unit,
    onNewAddressScreen: () -> Unit,
    onDefaultAddressScreen: () -> Unit,
    backToBasketScreenClick: () -> Unit,
    shippingMethodViewModel: ShippingMethodViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        shippingMethodViewModel.uiEvents.collect { event ->
            when (event) {
                ShippingMethodUiEvents.OnHomeScreen -> {
                    onHomeScreen()
                }

                ShippingMethodUiEvents.OnNewAddressScreen -> {
                    onNewAddressScreen()
                }

                ShippingMethodUiEvents.OnDefaultAddress -> {
                    onDefaultAddressScreen()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopShippingBar(
                backToBasketScreenClick = {
                    backToBasketScreenClick()
                }
            )
        },
        bottomBar = {
            BottomShippingBar(
                onShippingInformationClick = {
                    shippingMethodViewModel.onEvent(
                        ShippingMethodEvents.OnNextButtonClick
                    )
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = BorderColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(22.dp))
                Image(
                    painter = painterResource(R.drawable.shipping_wizard),
                    contentDescription = null,
                    modifier = Modifier
                        .width(297.dp)
                        .height(61.dp)
                )
            }
            Spacer(modifier = Modifier.height(52.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 17.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                DeliveryOptionBox(
                    deliveryName = "Standard Delivery",
                    deliveryDescription = "Order will be delivered between 3 - 4 business\n" +
                            "days straights to your doorstep.",
                    coast = 3,
                    onActive = {
                        shippingMethodViewModel.onEvent(
                            ShippingMethodEvents.Standard
                        )
                    }
                )
                DeliveryOptionBox(
                    deliveryName = "Next Day Delivery",
                    deliveryDescription = "Order will be delivered between 3 - 4 business\n" +
                            "days straights to your doorstep.",
                    coast = 5,
                    onActive = {
                        shippingMethodViewModel.onEvent(
                            ShippingMethodEvents.NextDay
                        )
                    }
                )
                DeliveryOptionBox(
                    deliveryName = "Nominated Delivery",
                    deliveryDescription = "Order will be delivered between 3 - 4 business\n" +
                            "days straights to your doorstep.",
                    coast = 3,
                    onActive = {
                        shippingMethodViewModel.onEvent(
                            ShippingMethodEvents.Nominated
                        )
                    }
                )
            }
        }
        MethodDialog(
            openDialog = shippingMethodViewModel.openDialog.value,
            onDissMiss = { shippingMethodViewModel.onDissMissRequest() },
            onNewAddressClick = {
                shippingMethodViewModel.onDialogEvent(
                    MethodDialogEvent.OnNewAddressScreen
                )
            },
            onCancelOrderClick = {
                shippingMethodViewModel.onDialogEvent(
                    MethodDialogEvent.OnCancelOrder
                )
            }
        )
    }
}

