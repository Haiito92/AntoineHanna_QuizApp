package com.example.quiz.data

sealed interface ChooseAnswerResult
{
    data object Correct: ChooseAnswerResult
    data object Wrong: ChooseAnswerResult
}