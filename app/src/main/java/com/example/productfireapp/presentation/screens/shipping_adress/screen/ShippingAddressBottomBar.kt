package com.example.productfireapp.presentation.screens.shipping_adress.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.DarkPrimary

@Composable
fun ShippingAddressBottomBar(
    onPaymentMethodClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 17.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(
                    color = DarkPrimary,
                    shape = RoundedCornerShape(5.dp)
                )
                .clickable {
                    onPaymentMethodClick()
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Next",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(600)
                )
            )
        }
        Spacer(modifier = Modifier.height(22.dp))
    }
}

