package com.example.quiz.data

sealed interface StartQuizResult {
    data object Success: StartQuizResult
    data object Error: StartQuizResult
}