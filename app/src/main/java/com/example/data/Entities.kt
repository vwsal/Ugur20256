package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exam_results")
data class ExamResultEntity(
    @PrimaryKey val studentId: String,
    val fullName: String,
    val sector: String, // Azərbaycan / Rus
    val groupNumber: String, // I, II, III, IV, V
    val totalScore: Double,
    val mathScore: Double,
    val nativeLangScore: Double,
    val foreignLangScore: Double,
    val examName: String,
    val rank: Int,
    val date: String
)

@Entity(tableName = "quiz_history")
data class QuizHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val quizTitle: String,
    val score: Int,
    val totalQuestions: Int,
    val date: String
)

@Entity(tableName = "contact_messages")
data class ContactMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phone: String,
    val message: String,
    val date: String
)
