package com.example.productfireapp.presentation.screens.basket_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.productfireapp.presentation.screens.basket_screen.ui.CartBottomBar
import com.example.productfireapp.presentation.screens.basket_screen.ui.CartTopBar
import com.example.productfireapp.presentation.screens.basket_screen.ui.SwipeItem
import com.example.productfireapp.presentation.screens.basket_screen.viewModel.BasketScreenViewModel
import com.example.productfireapp.ui.theme.CustomGray

@Composable
fun BasketScreen(
    backClick: () -> Unit,
    onShippingMethodNavigate: () -> Unit
) {
    val basketItemViewModel: BasketScreenViewModel = hiltViewModel()

    val basketItems = basketItemViewModel.basketItemState.collectAsState()

    val items = basketItems.value

    val sum = items.sumOf { item ->
        item.coast * item.count
    }

    val shippingCharge = basketItemViewModel.shippingCharges.collectAsState()

    val totalPrice = basketItemViewModel.totalPrice.collectAsState()

    if (basketItems.value.isNotEmpty()) {
        Scaffold(
            topBar = {
                CartTopBar(
                    backToHomeScreenClick = {
                        backClick()
                    }
                )
            },
            bottomBar = {
                CartBottomBar(
                    subtotal = sum,
                    shippingCharge = shippingCharge.value,
                    total = totalPrice.value,
                    onShippingMethodNavigate = {
                        onShippingMethodNavigate()
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(color = CustomGray.copy(alpha = 0.2f))
            ) {
                Spacer(modifier = Modifier.height(26.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 17.dp)
                ) {
                    items(items) { item ->
                        SwipeItem(
                            vegetable = item,
                            onDeleteClick = { basketItemViewModel.delete(item.id) }
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                    }
                }
            }
        }
    } else {
        EmptyBasketScreen(
            backClick = {
                backClick()
            }
        )
    }
}


