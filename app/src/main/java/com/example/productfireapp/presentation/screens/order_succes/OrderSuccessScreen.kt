package com.example.productfireapp.presentation.screens.order_succes


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productfireapp.R
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.CustomGray

@Composable
fun OrderSuccessScreen(
    backClick: () -> Unit,
    onTrackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            OrderSuccessTopBar(
                backClick = {
                    backClick()
                }
            )
        },
        bottomBar = {
            OrderSuccessBottomBar(
                onTrackOrderClick = {
                    onTrackClick()
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = CustomGray.copy(alpha = 0.2f))
                ,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.succes_image),
                contentDescription = null,
                modifier = Modifier
                    .width(99.dp)
                    .height(115.dp)
            )
            Spacer(modifier = Modifier.height(36.dp))
            Text(
                text = "Your order was",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600),
                    lineHeight = 26.sp
                )
            )
            Text(
                text = "succesfull !",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600),
                    lineHeight = 26.sp
                )
            )
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = "You will get a response within",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                    color = CustomGray
                )
            )
            Text(
                text = "a few minutes.",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                    color = CustomGray
                )
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewOrder() {
    OrderSuccessScreen(
        backClick = {},
        onTrackClick = {}
    )
}