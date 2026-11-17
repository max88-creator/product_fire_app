package com.example.productfireapp.add_credit_card.view_model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.domain.models.CreditCart
import com.example.productfireapp.domain.repositories.CreditCartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddCreditCardViewModel @Inject constructor(
    private val repository: CreditCartRepository
) : ViewModel(), AddCreditCardController {
    private val _state = MutableStateFlow(
        value = AddCreditCardState()
    )
    val state = _state.asStateFlow()

    override var nameValue: MutableState<String> = mutableStateOf("")
        private set
    override var numberValue: MutableState<String> = mutableStateOf("")
        private set
    override var monthValue: MutableState<String> = mutableStateOf("")
        private set
    override var yearValue: MutableState<String> = mutableStateOf("")
        private set
    override var cvvValue: MutableState<String> = mutableStateOf("")
        private set
    override var isNameTfActive = mutableStateOf(false)
        private set
    override var isNumberTfActive = mutableStateOf(false)
        private set
    override var isMonthYearTfActive = mutableStateOf(false)
        private set
    override var isCvvTfActive = mutableStateOf(false)
        private set

    override fun onDissMissRequest() {

    }

    fun onEvent(event: AddCreditCardEvent) {
        when (event) {
            is AddCreditCardEvent.OnNameBoxClick -> {
                isNameTfActive.value = true
                isNumberTfActive.value = false
                isMonthYearTfActive.value = false
                isCvvTfActive.value = false
            }

            is AddCreditCardEvent.OnNumberBoxClick -> {
                isNumberTfActive.value = true
                isNameTfActive.value = false
                isMonthYearTfActive.value = false
                isCvvTfActive.value = false
            }

            is AddCreditCardEvent.OnMonthYearBoxClick -> {
                isMonthYearTfActive.value = true
                isNumberTfActive.value = false
                isNameTfActive.value = false
                isCvvTfActive.value = false
            }

            is AddCreditCardEvent.OnCvvBoxClick -> {
                isCvvTfActive.value = true
                isMonthYearTfActive.value = false
                isNumberTfActive.value = false
                isNameTfActive.value = false
            }

            is AddCreditCardEvent.OnDissMissRequest -> {
                isCvvTfActive.value = false
                isMonthYearTfActive.value = false
                isNumberTfActive.value = false
                isNameTfActive.value = false
            }
            is AddCreditCardEvent.OnNameValueChange -> {
                nameValue.value = event.name
            }
            is AddCreditCardEvent.OnNumberValueChange -> {
                numberValue.value = event.number
            }
            is AddCreditCardEvent.OnMonthValueChange -> {
                monthValue.value = event.month
            }
            is AddCreditCardEvent.OnYearValueChange -> {
                yearValue.value = event.year
            }
            is AddCreditCardEvent.OnCvvValueChange -> {
                cvvValue.value = event.cvv
            }
        }
    }
    fun insertCard(item: CreditCart) {
        viewModelScope.launch {
            repository.insertCart(item)
        }
    }
}

