package com.example.productfireapp.presentation.screens.shipping_adress.question_screen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.productfireapp.R
import com.example.productfireapp.presentation.screens.shipping_adress.question_screen.viewModel.QuestionEvents
import com.example.productfireapp.presentation.screens.shipping_adress.question_screen.viewModel.QuestionScreenViewModel
import com.example.productfireapp.presentation.screens.shipping_adress.question_screen.viewModel.QuestionUiEvents
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.CustomGray

@Composable
fun QuestionScreen(
    backClick: () -> Unit = {},
    onAddCardScreen: () -> Unit = {},
    onOrderSuccess: () -> Unit = {},
    onCancelClick: () -> Unit = {},
    questionVM: QuestionScreenViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        questionVM.uiEvents.collect { events ->
            when(events) {
                QuestionUiEvents.OnAddNavigate -> {
                    onAddCardScreen()
                }
                QuestionUiEvents.OnHomeScreenNavigate -> {
                    onCancelClick()
                }
                QuestionUiEvents.OnSuccessNavigate -> {
                    onOrderSuccess()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            QuestionTopBar(
                backClick = {
                    backClick()
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = CustomGray.copy(alpha = 0.2f))
                .padding(horizontal = 17.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(45.dp))
            Text(
                text = "You haven't added a credit card yet.",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 19.sp,
                    fontWeight = FontWeight(500)
                )
            )
            Text(
                text = "Would you like to add one?",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 19.sp,
                    fontWeight = FontWeight(500)
                )
            )
            Spacer(modifier = Modifier.height(35.dp))
            QuestionButton(
                image = R.drawable.credit_image,
                message = "Add a new card",
                onActiveClick = {
                    questionVM.onEvent(
                        QuestionEvents.OnAddNavigate
                    )
                  //  onAddCardScreen()
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            QuestionButton(
                image = R.drawable.cash_image,
                message = "Pay with cash",
                onActiveClick = {
                    questionVM.onEvent(
                        QuestionEvents.OnSuccessNavigate
                    )
                  //  onOrderSuccess()
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            QuestionButton(
                image = R.drawable.chancel_image,
                message = "Cancel order",
                onActiveClick = {
                    questionVM.onEvent(
                        QuestionEvents.OnCancelOrderClick
                    )
                        //  onCancelClick()
                }
            )
        }
    }
}

