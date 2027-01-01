package com.example.productfireapp.presentation.screens.shipping_adress.question_screen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class QuestionScreenViewModel @Inject constructor(
    private val basketRepository: BasketItemRepository
): ViewModel() {
    private val _uiEvents = Channel<QuestionUiEvents>(Channel.BUFFERED)
    val uiEvents = _uiEvents.receiveAsFlow()

    fun onEvent(events: QuestionEvents) {
        viewModelScope.launch {
            when(events) {
                is QuestionEvents.OnCancelOrderClick -> {
                    basketRepository.resetChosenItems()
                    _uiEvents.send(
                        QuestionUiEvents.OnHomeScreenNavigate
                    )
                }
                is QuestionEvents.OnAddNavigate -> {
                   _uiEvents.send(
                       QuestionUiEvents.OnAddNavigate
                   )
                }
                is QuestionEvents.OnSuccessNavigate -> {
                    basketRepository.resetChosenItems()
                    _uiEvents.send(
                        QuestionUiEvents.OnSuccessNavigate
                    )
                }
            }
        }
    }
}

