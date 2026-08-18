package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UgurRepository(private val dao: UgurDao) {
    fun searchExamResults(query: String): Flow<List<ExamResultEntity>> {
        return flow {
            // Seed sample if needed or query dao
            val localResults = UgurDataSource.sampleExamResults.filter {
                it.studentId.contains(query, ignoreCase = true) || it.fullName.contains(query, ignoreCase = true)
            }
            emit(localResults)
        }
    }

    suspend fun saveQuizResult(title: String, score: Int, total: Int) {
        dao.insertQuizHistory(
            QuizHistoryEntity(
                quizTitle = title,
                score = score,
                totalQuestions = total,
                date = "Bugün"
            )
        )
    }

    fun getQuizHistory(): Flow<List<QuizHistoryEntity>> {
        return dao.getQuizHistory()
    }

    suspend fun saveContactMessage(name: String, phone: String, message: String) {
        dao.insertContactMessage(
            ContactMessageEntity(
                name = name,
                phone = phone,
                message = message,
                date = "Bugün"
            )
        )
    }
}
