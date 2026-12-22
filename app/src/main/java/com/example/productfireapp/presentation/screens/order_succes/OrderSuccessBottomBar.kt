package com.example.productfireapp.presentation.screens.order_succes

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
import com.example.productfireapp.ui.theme.CustomGray
import com.example.productfireapp.ui.theme.DarkPrimary

@Composable
fun OrderSuccessBottomBar(
    onTrackOrderClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = CustomGray.copy(alpha = 0.2f))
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
                    onTrackOrderClick()
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Track order",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(600)
                )
            )
        }
        Spacer(modifier = Modifier.height(29.dp))
    }
}