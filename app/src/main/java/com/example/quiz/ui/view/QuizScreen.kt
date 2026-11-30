package com.example.quiz.ui.view

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun QuizScreen(viewModel: QuizViewModel) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .padding(16.dp)
            .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(modifier = Modifier
                .fillMaxWidth(),

            ) {
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    when (state)
                    {
                        is QuizUIState.WaitingStart -> {
                            QuizStartContent(viewModel::onStartQuiz)
                        }
                        is QuizUIState.AnsweringQuestion -> {
                            QuizQuestionContent(
                                state = state as QuizUIState.AnsweringQuestion,
                                onConfirmAnswer = { viewModel.onAnswerConfirmed(it) },
                                onShowNextQuestion = { viewModel.onShowNextQuestion() }
                            )
                        }
                        is QuizUIState.End -> {
                            QuizEndContent(
                                state as QuizUIState.End,
                                viewModel::onRestartQuiz
                            )
                        }
                    }

                }
            }
        }
    }
}

@Composable
fun QuizStartContent(
    onStartQuiz: () -> Unit
){
    Text("Welcome to Quiz App !",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )

    Button(onClick = {
        onStartQuiz()
    }) {
        Text("Start Quiz")
    }
}

@Composable
fun QuizQuestionContent(
    state : QuizUIState.AnsweringQuestion,
    onConfirmAnswer: (String) -> Unit,
    onShowNextQuestion: () -> Unit
){
    var selectedAnswer by rememberSaveable { mutableStateOf("") }

    Text(state.currentQuestion.question,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center)

    Column(modifier = Modifier
        .fillMaxWidth(),
    ) {

        for (i in state.currentQuestion.choices.indices) {
            AnswerCheckBox(
                choice = state.currentQuestion.choices[i],
                checked = selectedAnswer == state.currentQuestion.choices[i],
                enabled = !state.questionAnswered,
                onClick = { choice -> selectedAnswer = choice },
            )
        }
    }

    if(state.questionAnswered){

        Text(
            if (state.correctAnswer) "Bravo!" else "Not right! ${state.currentQuestion.explanation}",
            color =  if (state.correctAnswer) Color.Green else Color.Red,
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center
        )

        Button(
            onClick = { onShowNextQuestion() }
        ) {
            Text("Next")
        }
    }
    else
    {
        Button(
            onClick = {
                onConfirmAnswer(selectedAnswer)
                selectedAnswer = ""
            },
            enabled = selectedAnswer.isNotBlank()
        ) {
            Text("Confirm")
        }
    }

    Text(
        "${state.currentQuestionIndex} / ${state.amountOfQuestions}",
        style = MaterialTheme.typography.bodySmall,
        fontStyle = FontStyle.Italic
    )

}

@Composable
fun AnswerCheckBox(
    choice: String,
    checked: Boolean,
    enabled: Boolean,
    onClick: (String) -> Unit
){
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(onCheckedChange = {
            onClick(choice)
        },
            checked = checked,
            enabled = enabled
        )
        Text(choice)
    }
}

@Composable
fun QuizEndContent(
    state: QuizUIState.End,
    onRestartQuiz: () -> Unit
){
    Text("End of the quiz !",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )


    Text("${state.score} / ${state.maxScore}", style = MaterialTheme.typography.headlineMedium)

    Button(onClick = {
        onRestartQuiz()
    }) {
        Text("Restart Quiz")
    }
}