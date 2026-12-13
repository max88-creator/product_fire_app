package com.example.productfireapp.question_screen.viewModel

sealed interface QuestionUiEvents {
    object OnHomeScreenNavigate: QuestionUiEvents
    object OnSuccessNavigate: QuestionUiEvents
    object OnAddNavigate: QuestionUiEvents
}

