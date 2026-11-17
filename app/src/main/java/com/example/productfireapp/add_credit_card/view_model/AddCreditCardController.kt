package com.example.productfireapp.add_credit_card.view_model

import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.MutableStateFlow

interface AddCreditCardController {
    val nameValue: MutableState<String>
    val numberValue: MutableState<String>
    val monthValue: MutableState<String>
    val yearValue: MutableState<String>
    val cvvValue: MutableState<String>
    val isNameTfActive: MutableState<Boolean>
    val isNumberTfActive: MutableState<Boolean>
    val isMonthYearTfActive: MutableState<Boolean>
    val isCvvTfActive: MutableState<Boolean>
    fun onDissMissRequest()
}
