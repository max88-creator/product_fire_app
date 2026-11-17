package com.example.productfireapp.add_credit_card.view_model

import com.google.firestore.v1.Value

sealed class AddCreditCardEvent {
    object OnNameBoxClick : AddCreditCardEvent()
    object OnNumberBoxClick : AddCreditCardEvent()
    object OnMonthYearBoxClick: AddCreditCardEvent()
    object OnCvvBoxClick: AddCreditCardEvent()
    data class OnNameValueChange(val name: String): AddCreditCardEvent()
    data class OnNumberValueChange(val number: String): AddCreditCardEvent()
    data class OnMonthValueChange(val month: String): AddCreditCardEvent()
    data class OnYearValueChange(val year: String): AddCreditCardEvent()
    data class OnCvvValueChange(val cvv: String): AddCreditCardEvent()
    object OnDissMissRequest: AddCreditCardEvent()
}

