package com.example.quiz.data

sealed interface NextQuestionResult {
    data object FoundNextQuestion: NextQuestionResult
    data object NoQuestionLeft: NextQuestionResult
    data object Error: NextQuestionResult
}