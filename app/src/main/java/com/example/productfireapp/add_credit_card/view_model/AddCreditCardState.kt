package com.example.productfireapp.add_credit_card.view_model

data class AddCreditCardState(
    val isNameTfActive: Boolean = false,
    val isNumberTfActive: Boolean = false,
    val isMonthYearTfActive: Boolean = false,
    val isCvvTfActive: Boolean = false
)