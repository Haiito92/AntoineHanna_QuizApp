package com.example.quiz.ui.view

data class QuestionUI (
    val question: String,
    val choices: List<String>,
    val correctAnswer : String,
    val explanation: String
)