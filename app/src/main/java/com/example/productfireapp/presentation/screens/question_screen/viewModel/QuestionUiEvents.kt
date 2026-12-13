package com.example.productfireapp.presentation.screens.question_screen.viewModel

sealed interface QuestionUiEvents {
    object OnHomeScreenNavigate: QuestionUiEvents
    object OnSuccessNavigate: QuestionUiEvents
    object OnAddNavigate: QuestionUiEvents
}

