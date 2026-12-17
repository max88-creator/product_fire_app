package com.example.productfireapp.track_order

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.productfireapp.R
import com.example.productfireapp.ui.theme.CustomGray

@Composable
fun TrackOrderScreen(
    backClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TrackOrderTopBar(
                backClick = {
                    backClick()
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = CustomGray.copy(alpha = 0.2f))
                .padding(start = 17.dp, end = 17.dp, top = 20.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.track_order_image_content),
                contentDescription = null,
                modifier = Modifier
                    .width(380.dp)
                    .height(679.dp)
            )
        }
    }
}