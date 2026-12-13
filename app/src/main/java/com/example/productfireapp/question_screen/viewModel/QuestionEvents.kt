package com.example.productfireapp.question_screen.viewModel

sealed class QuestionEvents {
    object OnCancelOrderClick: QuestionEvents()
    object OnSuccessNavigate: QuestionEvents()
    object OnAddNavigate: QuestionEvents()
}
