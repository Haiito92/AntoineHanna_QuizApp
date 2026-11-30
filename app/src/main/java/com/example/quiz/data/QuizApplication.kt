package com.example.quiz.data

import android.app.Application

class QuizApplication: Application() {

    val quizRepository by lazy { QuizRepository() }
}