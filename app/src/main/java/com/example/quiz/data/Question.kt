package com.example.quiz.data

import androidx.room.Entity

data class Question(
    val question: String,
    val choices: List<String>,
    val correctAnswer : String,
    val explanation: String
)