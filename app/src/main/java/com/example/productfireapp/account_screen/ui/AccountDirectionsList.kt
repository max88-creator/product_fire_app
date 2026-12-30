package com.example.productfireapp.account_screen.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productfireapp.R
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.Primary

@Composable
@Preview(showBackground = true)
fun AccountDirectionsList() {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(27.dp)
    ) {
        DirectionItem(
            icon = R.drawable.rounded_person_icon,
            text = "About me",
            iconModifier = Modifier
                .size(20.dp)
        )
        DirectionItem(
            icon = R.drawable.order_box,
            text = "My Orders",
            iconModifier = Modifier
                .size(19.dp)
        )
        DirectionItem(
            icon = R.drawable.empty_heart,
            text = "My Favorites",
            iconModifier = Modifier
                .width(18.dp)
                .height(16.dp)
        )
        DirectionItem(
            icon = R.drawable.location,
            text = "My Address",
            iconModifier = Modifier
                .width(15.dp)
                .height(20.dp)
        )
        DirectionItem(
            icon = R.drawable.credit_card_icon,
            text = "Credit Cards",
            iconModifier = Modifier
                .width(20.dp)
                .height(13.dp)
        )
        DirectionItem(
            icon = R.drawable.transaction_icon,
            text = "Transactions",
            iconModifier = Modifier
                .size(22.dp)
        )
        DirectionItem(
            icon = R.drawable.bell_icon,
            text = "Notifications",
            iconModifier = Modifier
                .width(19.dp)
                .height(23.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Icon(
                painter = painterResource(R.drawable.sign_out_icon),
                contentDescription = null,
                tint = Primary,
                modifier = Modifier
                    .size(21.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Sign out",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight(600)
                )
            )
        }
    }
}