package com.example.productfireapp.presentation.screens.shipping_adress.question_screen.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.productfireapp.R

@Composable
fun QuestionTopBar(
    backClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 17.dp)
    ) {
        Spacer(modifier = Modifier.height(29.dp))
        IconButton(
            onClick = {
                backClick()
            }
        ) {
            Icon(
                painter = painterResource(R.drawable.back_arrow),
                contentDescription = null,
                modifier = Modifier
                    .width(23.dp)
                    .height(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}
