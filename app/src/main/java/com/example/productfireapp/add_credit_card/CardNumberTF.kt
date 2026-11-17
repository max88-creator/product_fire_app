package com.example.productfireapp.add_credit_card

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productfireapp.R
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.CustomGray
import com.example.productfireapp.ui.theme.IconGrey

@Composable
fun CardNumberTF(
    value: String,
    onValueChange: (String) -> Unit
) {
    val letterSpace = 15.sp * 0.03f
    TextField(
        value = value,
        onValueChange = { onValueChange(it) },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(
                color = Color.White,
                shape = RoundedCornerShape(5.dp)
            ),
//        leadingIcon = {
//            Icon(
//                painter = painterResource(R.drawable.credit_card_icon),
//                contentDescription = null,
//                modifier = Modifier
//                    .width(26.dp)
//                    .height(17.dp),
//                tint = IconGrey
//            )
//        },
//        label = {
//            Text(
//                text = "Name on the card",
//                style = TextStyle(
//                    fontFamily = AppFontFamily,
//                    fontSize = 15.sp,
//                    fontWeight = FontWeight(500),
//                    color = CustomGray,
//                    letterSpacing = letterSpace
//                )
//            )
//        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Number
        ),
        singleLine = true
    )
}