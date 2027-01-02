package com.example.productfireapp.account_screen.greetingscreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.example.productfireapp.ui.theme.Blue

@Composable
fun RegistrationButton(
    onRegistrateClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(
                color = Blue.copy(alpha = 0.9f),
                shape = RoundedCornerShape(size = 25.dp)
            )
            .clickable {
                onRegistrateClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Insert",
            style = TextStyle(
                fontFamily = AppFontFamily,
                fontSize = 21.sp,
                fontWeight = FontWeight(550),
                color = Color.White
            )
        )
    }
}