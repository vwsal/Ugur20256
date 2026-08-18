package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.UgurViewModel
import com.example.ui.theme.UgurPrimary
import com.example.ui.theme.UgurSecondary

@Composable
fun QuizPlayScreen(quizId: String, viewModel: UgurViewModel, onFinish: () -> Unit) {
    val quiz = com.example.data.UgurDataSource.sampleQuizzes.find { it.id == quizId }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    var isSubmitted by remember { mutableStateOf(false) }
    var finalScore by remember { mutableStateOf(0) }

    if (quiz == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Sınaq tapılmadı.", color = MaterialTheme.colorScheme.onBackground)
        }
        return
    }

    val questions = quiz.questions
    val currentQ = questions[currentQuestionIndex]

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = quiz.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "${currentQuestionIndex + 1}/${questions.size}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = UgurPrimary
                )
            }
        }

        if (!isSubmitted) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Sual ${currentQuestionIndex + 1}: ${currentQ.questionText}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        currentQ.options.forEachIndexed { optIndex, optionText ->
                            val isSelected = selectedAnswers[currentQuestionIndex] == optIndex
                            OutlinedButton(
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { selectedAnswers[currentQuestionIndex] = optIndex },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isSelected) UgurPrimary.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface,
                                    contentColor = if (isSelected) UgurPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Start,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(selected = isSelected, onClick = { selectedAnswers[currentQuestionIndex] = optIndex })
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = optionText, fontSize = 14.sp)
                                }
                            }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (currentQuestionIndex > 0) {
                        OutlinedButton(
                            onClick = { currentQuestionIndex-- },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Əvvəlki")
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    if (currentQuestionIndex < questions.size - 1) {
                        Button(
                            onClick = { currentQuestionIndex++ },
                            colors = ButtonDefaults.buttonColors(containerColor = UgurPrimary),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Növbəti")
                        }
                    } else {
                        Button(
                            onClick = {
                                var score = 0
                                questions.forEachIndexed { index, q ->
                                    if (selectedAnswers[index] == q.correctOptionIndex) {
                                        score++
                                    }
                                }
                                finalScore = score
                                isSubmitted = true
                                viewModel.submitQuiz(quiz.title, score, questions.size)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = UgurSecondary),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("İmtahanı Bitir", color = UgurPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "İmtahan Tamamlandı!",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Nəticəniz: $finalScore / ${questions.size}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = UgurPrimary
                        )
                        Text(
                            text = if (finalScore >= 4) "Əla nəticədir! Təbriklər!" else "Yaxşıdır, lakin daha çox çalışmaq lazımdır.",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        Button(
                            onClick = onFinish,
                            colors = ButtonDefaults.buttonColors(containerColor = UgurPrimary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Geri qayıt")
                        }
                    }
                }
            }
        }
    }
}
