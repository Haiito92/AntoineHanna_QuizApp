package com.example.quiz.data

sealed interface ResetQuizResult {
    data object WasReset: ResetQuizResult
    data object Error: ResetQuizResult
}