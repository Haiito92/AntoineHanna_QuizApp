package com.example.quiz.ui.view

import androidx.lifecycle.ViewModel
import com.example.quiz.data.ChooseAnswerResult
import com.example.quiz.data.NextQuestionResult
import com.example.quiz.data.QuizRepository
import com.example.quiz.data.ResetQuizResult
import com.example.quiz.data.StartQuizResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class QuizViewModel(
    private val quizRepository: QuizRepository
): ViewModel() {

    private val _state = MutableStateFlow<QuizUIState>(
        QuizUIState.WaitingStart)
    val state: StateFlow<QuizUIState> = _state.asStateFlow()

    fun onStartQuiz(){
        val result = quizRepository.startQuiz()

        when(result){
            is StartQuizResult.Success -> {
                _state.update {

                    val currentQuestion = quizRepository.getCurrentQuestion()
                    QuizUIState.AnsweringQuestion(
                        currentQuestion = QuestionUI(
                            question = currentQuestion.question,
                            choices = currentQuestion.choices,
                            correctAnswer = currentQuestion.correctAnswer,
                            explanation = currentQuestion.explanation
                        ),

                        questionAnswered = false,
                        correctAnswer = false,
                        currentQuestionIndex = quizRepository.getCurrentQuestionNumber(),
                        amountOfQuestions = quizRepository.getAmountOfQuestions()
                    )
                }
            }
            is StartQuizResult.Error -> {}
        }
    }

    fun onAnswerConfirmed(answer: String){
        val currentState = _state.value as? QuizUIState.AnsweringQuestion ?: return

        val result = quizRepository.chooseAnswer(answer)

        var correctAnswer = false;
        when(result){
            is ChooseAnswerResult.Correct -> {correctAnswer = true}
            is ChooseAnswerResult.Wrong -> {}
        }

        _state.update {  currentState.copy(correctAnswer = correctAnswer, questionAnswered = true) }
    }

    fun onShowNextQuestion(){
        val result = quizRepository.nextQuestion()

        when (result){
            is NextQuestionResult.FoundNextQuestion -> {
                _state.update {

                    val currentQuestion = quizRepository.getCurrentQuestion()
                    QuizUIState.AnsweringQuestion(
                        currentQuestion = QuestionUI(
                            question = currentQuestion.question,
                            choices = currentQuestion.choices,
                            correctAnswer = currentQuestion.correctAnswer,
                            explanation = currentQuestion.explanation
                        ),
                        correctAnswer = false,
                        questionAnswered = false,
                        currentQuestionIndex = quizRepository.getCurrentQuestionNumber(),
                        amountOfQuestions = quizRepository.getAmountOfQuestions()
                    )
                }
            }
            is NextQuestionResult.NoQuestionLeft -> {
                _state.update { QuizUIState.End(quizRepository.score, quizRepository.getMaxScore()) }
            }
            is NextQuestionResult.Error -> {}
        }
    }

    fun onRestartQuiz(){
        val result = quizRepository.resetQuiz()
        when(result){
            is ResetQuizResult.WasReset -> { _state.update { QuizUIState.WaitingStart }}
            is ResetQuizResult.Error -> {}
        }
    }
}