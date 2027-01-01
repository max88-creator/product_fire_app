package com.example.productfireapp.account_screen.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productfireapp.R
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.Primary

@Composable
fun DirectionItem(
    icon: Int,
    text: String,
    onNavigateClick: () -> Unit,
    iconModifier: Modifier = Modifier
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = Primary,
                modifier = iconModifier
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = text,
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight(600)
                )
            )
        }
        Icon(
            painter = painterResource(R.drawable.forward_arrow),
            contentDescription = null,
            modifier = Modifier
                .width(11.dp)
                .height(18.dp)
                .clickable {
                    onNavigateClick()
                }
        )
    }
}