package com.example.quiz.ui.view

import com.example.quiz.data.Question

sealed interface QuizUIState {
    data object WaitingStart: QuizUIState
    data class AnsweringQuestion(
        val currentQuestion: QuestionUI,
        val questionAnswered: Boolean,
        val correctAnswer: Boolean,
        val currentQuestionIndex: Int,
        val amountOfQuestions: Int,
    ): QuizUIState
    data class End(
        val score: Int,
        val maxScore: Int
    ): QuizUIState
}