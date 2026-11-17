package com.example.productfireapp.add_credit_card

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productfireapp.R
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.DarkPrimary
import com.example.productfireapp.ui.theme.RedCircle
import com.example.productfireapp.ui.theme.YellowCircle

@Composable
fun CreditCardImage(
    cardNumberOnCard: String,
    nameOnCard: String,
    montOnCard: String,
    yearOnCard: String
) {
    val letterSpace = 18.sp * 0.03f
    val middleLetterSpace = 12.sp * 0.03f
    val displayNumber = formatCardNumber(cardNumberOnCard)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(10.dp))
    ) {
        Image(
            painter = painterResource(R.drawable.credit_card_work_example),
            contentDescription = null,
            modifier = Modifier
                .width(380.dp)
                .height(189.dp)
        )
        Box(
            modifier = Modifier
                .padding(top = 61.dp, start = 21.dp),
            content = {
                Text(
                    text = displayNumber,
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 18.sp,
                        fontWeight = FontWeight(500),
                        letterSpacing = letterSpace,
                        color = Color.White
                    )
                )
            }
        )
        Box(
            modifier = Modifier
                .padding(top = 143.dp, start = 21.dp),
            content = {
                Text(
                    text = nameOnCard.uppercase(),
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight(600),
                        letterSpacing = middleLetterSpace,
                        color = Color.White
                    )
                )
            }
        )
        Box(
            modifier = Modifier
                .padding(top = 143.dp, start = 290.dp),
            content = {
                Text(
                    text = "$montOnCard/$yearOnCard",
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight(600),
                        letterSpacing = middleLetterSpace,
                        color = Color.White
                    )
                )
            }
        )
    }


}

fun formatCardNumber(input: String): String {
    val digits = input.filter { it.isDigit() }

    val limited = digits.take(16)

    return buildString {
        var index = 0
        while (index < limited.length) {
            append(limited.substring(index, minOf(index + 4, limited.length)))
            if (index + 4 < limited.length) {
                append(" ")
            }
            index += 4
        }
    }
}