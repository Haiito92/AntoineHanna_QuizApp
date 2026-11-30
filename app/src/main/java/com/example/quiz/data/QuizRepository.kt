package com.example.quiz.data


class QuizRepository()
{
    var score = 0
        private set

    private val _allQuestions = listOf(
        Question(
            question = "On what planet do we live ?",
            choices = listOf("Earth","The Moon","Jupiter" ),
            correctAnswer = "Earth",
            explanation = "We live on earth."
        ),
        Question(
            question = "What is the color of Mars ?",
            choices = listOf("Red","Blue","Green" ),
            correctAnswer = "Red",
            explanation = "Mars is red."
        ),
        Question(
            question = "What is the smallest planet of the system ?",
            choices = listOf("Venus","Pluto","Mercury" ),
            correctAnswer = "Mercury",
            explanation = "It's Mercury. Pluto is not considered a planet."
        ),
        Question(
            question = "What is the name of our Galaxy ?",
            choices = listOf("Andromeda","Milky Way","Pegasus" ),
            correctAnswer = "Milky Way",
            explanation = "It's Milky Way."
        ),
        Question(
            question = "What is the sun primarily made of ?",
            choices = listOf("Helium","Oxygen","Hydrogen" ),
            correctAnswer = "Hydrogen",
            explanation = "It's mostly made of Hydrogen."
        ),
        Question(
            question = "What planet are before and after Earth ?",
            choices = listOf("Venus and Mars","Venus and Jupiter","Mars and Jupiter" ),
            correctAnswer = "Venus and Mars",
            explanation = "Our neighbours are Venus and Mars. Jupiter is after Mars."
        ),
        Question(
            question = "Which one is a moon of Jupiter?",
            choices = listOf("Europe","Asia","Africa" ),
            correctAnswer = "Europe",
            explanation = "It's Europe. The others are not real moons."
        )
    )

    private var _currentQuizQuestions = _allQuestions

    private var _currentQuestionIndex = 0

    fun getMaxScore() = _currentQuizQuestions.size
    fun getAmountOfQuestions() = _currentQuizQuestions.size
    fun getCurrentQuestionNumber() = _currentQuestionIndex + 1
    fun getCurrentQuestion() =_currentQuizQuestions[_currentQuestionIndex]

    fun startQuiz(): StartQuizResult{

        _currentQuizQuestions = _allQuestions.shuffled().take(5)
        _currentQuestionIndex = 0
        return StartQuizResult.Success
    }

    fun chooseAnswer(answer: String): ChooseAnswerResult{

        val currentQuestion = getCurrentQuestion()
        if(answer == currentQuestion.correctAnswer){
            score++

            return ChooseAnswerResult.Correct
        }

        return ChooseAnswerResult.Wrong
    }

    fun nextQuestion(): NextQuestionResult {
        _currentQuestionIndex ++

        if(_currentQuestionIndex >= _currentQuizQuestions.size){
            return NextQuestionResult.NoQuestionLeft
        }

        return NextQuestionResult.FoundNextQuestion
    }

    fun resetQuiz(): ResetQuizResult{
        _currentQuestionIndex = 0
        score = 0

        return ResetQuizResult.WasReset
    }
}