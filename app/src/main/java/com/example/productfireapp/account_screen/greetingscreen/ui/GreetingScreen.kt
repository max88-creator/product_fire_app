package com.example.productfireapp.account_screen.greetingscreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.productfireapp.account_screen.greetingscreen.viewModel.GreetingEvents
import com.example.productfireapp.account_screen.greetingscreen.viewModel.GreetingViewModel
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.CustomGray
import java.util.Locale

@Composable
fun GreetingScreen(
    backClick: () -> Unit,
    viewModel: GreetingViewModel = hiltViewModel()
) {
    val nameState = viewModel.nameState.collectAsStateWithLifecycle()
    val lastnameState = viewModel.lastnameState.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()
    val nameFocusRequester = remember { FocusRequester() }
    val lastnameFocusRequester = remember { FocusRequester() }

    val nameBringRequester = remember { BringIntoViewRequester() }
    val lastnameBringRequester = remember { BringIntoViewRequester() }
    Scaffold(
        topBar = {
            GreetingTopBar(
                backClick = { backClick() }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CustomGray.copy(alpha = 0.2f))
                .padding(paddingValues)
                .padding(horizontal = 25.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Nice to meet you!",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 27.sp,
                    fontWeight = FontWeight(600)
                )
            )
            Text(
                text = "Input your name & lastname",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 21.sp,
                    fontWeight = FontWeight(400)
                )
            )
            Text(
                text = "to create account",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 21.sp,
                    fontWeight = FontWeight(400)
                )
            )
            Spacer(modifier = Modifier.height(25.dp))
            GreetingTextField(
                value = nameState.value.capitalize(Locale.ROOT),
                label = "Input name",
                modifier = Modifier,
                isHintVisible = true,
                onValueChange = {
                    viewModel.onEvent(
                        GreetingEvents.OnNameChange(it)
                    )
                },
                onFocusChange = {}
            )
            Spacer(modifier = Modifier.height(15.dp))
            GreetingTextField(
                value = lastnameState.value.capitalize(Locale.ROOT),
                label = "Input lastname",
                modifier = Modifier,
                isHintVisible = true,
                onValueChange = {
                    viewModel.onEvent(
                        GreetingEvents.OnLastnameChange(it)
                    )
                },
                onFocusChange = {}
            )
            Spacer(modifier = Modifier.height(35.dp))
            RegistrationButton(
                onRegistrateClick = {
                    viewModel.insert()
                }
            )
        }
    }
}

