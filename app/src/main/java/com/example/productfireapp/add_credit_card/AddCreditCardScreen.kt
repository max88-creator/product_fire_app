package com.example.productfireapp.add_credit_card

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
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
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.productfireapp.R
import com.example.productfireapp.add_credit_card.view_model.AddCardSwitch
import com.example.productfireapp.add_credit_card.view_model.AddCreditCardEvent
import com.example.productfireapp.add_credit_card.view_model.AddCreditCardViewModel
import com.example.productfireapp.domain.models.CreditCart
import com.example.productfireapp.payment_method.data_text_fields.CvvTF
import com.example.productfireapp.payment_method.data_text_fields.NameOnCartTF
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.BorderColor

@Composable
fun AddCreditCardScreen(
    viewModel: AddCreditCardViewModel = hiltViewModel(),
    backClick: () -> Unit = {}
) {
    val letterSpace = 12.sp * 0.03f
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BorderColor)
            .clickable {
                viewModel.onEvent(
                    AddCreditCardEvent.OnDissMissRequest
                )
            }
    ) {
        Scaffold(
            topBar = {
                AddCardTopBar(
                    backTooMyCardsListClick = {
                        backClick()
                    }
                )
            },
            bottomBar = {
                AddCreditCartBottomBar(
                    backStackClick = {
                        backClick()
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(paddingValues)
            ) {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 17.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(33.dp))
                    CreditCardImage(
                        cardNumberOnCard = viewModel.numberValue.value,
                        nameOnCard = viewModel.nameValue.value,
                        montOnCard = viewModel.monthValue.value,
                        yearOnCard = viewModel.yearValue.value
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    if (viewModel.isNameTfActive.value) {
                        AddNameOnCardTf(
                            value = viewModel.nameValue.value,
                            onValueChange = {
                                viewModel.onEvent(
                                    AddCreditCardEvent.OnNameValueChange(
                                        name = it
                                    )
                                )
                            }
                        )
                    } else {
                        Image(
                            painter = painterResource(R.drawable.name_field),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .clip(shape = RoundedCornerShape(14.dp))
                                .clickable {
                                    viewModel.onEvent(
                                        AddCreditCardEvent.OnNameBoxClick
                                    )
                                }
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    if (viewModel.isNumberTfActive.value) {
                        CardNumberTF(
                            value = viewModel.numberValue.value,
                            onValueChange = {
                                viewModel.onEvent(
                                    AddCreditCardEvent.OnNumberValueChange(
                                        number = it
                                    )
                                )
                            }
                        )
                    } else {
                        Image(
                            painter = painterResource(R.drawable.number_field),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .clip(shape = RoundedCornerShape(14.dp))
                                .clickable {
                                    viewModel.onEvent(
                                        AddCreditCardEvent.OnNumberBoxClick
                                    )
                                }
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    if (viewModel.isMonthYearTfActive.value) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            MonthYearTF(
                                month = viewModel.monthValue.value,
                                year = viewModel.yearValue.value,
                                onMonthValueChange = {
                                    viewModel.onEvent(
                                        AddCreditCardEvent.OnMonthValueChange(
                                            month = it
                                        )
                                    )
                                },
                                onYearValueChange = {
                                    viewModel.onEvent(
                                        AddCreditCardEvent.OnYearValueChange(
                                            year = it
                                        )
                                    )
                                }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Image(
                                painter = painterResource(R.drawable.cvv_field),
                                contentDescription = null,
                                modifier = Modifier
                                    .width(187.dp)
                                    .height(60.dp)
                                    .clickable {
                                        viewModel.onEvent(
                                            AddCreditCardEvent.OnCvvBoxClick
                                        )
                                    }
                            )
                        }
                    } else if (viewModel.isCvvTfActive.value) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .clickable {
                                        viewModel.onEvent(
                                            AddCreditCardEvent.OnMonthYearBoxClick
                                        )
                                    },
                                content = {
                                    Image(
                                        painter = painterResource(R.drawable.expire_field),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .width(187.dp)
                                            .height(60.dp)

                                    )
                                }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            CvvTF(
                                cvvValue = viewModel.cvvValue.value,
                                onMonthValueChange = {
                                    viewModel.onEvent(
                                        AddCreditCardEvent.OnCvvValueChange(
                                            cvv = it
                                        )
                                    )
                                }
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .clickable {
                                        viewModel.onEvent(
                                            AddCreditCardEvent.OnMonthYearBoxClick
                                        )
                                    },
                                content = {
                                    Image(
                                        painter = painterResource(R.drawable.expire_field),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .width(187.dp)
                                            .height(60.dp)

                                    )
                                }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Image(
                                painter = painterResource(R.drawable.cvv_field),
                                contentDescription = null,
                                modifier = Modifier
                                    .width(187.dp)
                                    .height(60.dp)
                                    .clickable {
                                        viewModel.onEvent(
                                            AddCreditCardEvent.OnCvvBoxClick
                                        )
                                    }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 17.dp)
                    ) {
                        AddCardSwitch(
                            onSave = {
                                viewModel.insertCard(
                                    item = CreditCart(
                                        name = viewModel.nameValue.value,
                                        number = viewModel.numberValue.value,
                                        monthYear = "${viewModel.monthValue}${viewModel.yearValue}",
                                        cvv = viewModel.cvvValue.value,
                                        isDefault = true
                                    )
                                )
                            }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Save this card",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(500),
                                letterSpacing = letterSpace,
                                color = Color.White
                            )
                        )
                    }
                }
            }
        }
    }
}

