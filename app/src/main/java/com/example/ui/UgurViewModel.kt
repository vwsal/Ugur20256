package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class UgurViewModel(application: Application) : AndroidViewModel(application) {
    private val database = UgurDatabase.getDatabase(application)
    private val repository = UgurRepository(database.ugurDao())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<ExamResultEntity>>(emptyList())
    val searchResults: StateFlow<List<ExamResultEntity>> = _searchResults.asStateFlow()

    private val _selectedQuiz = MutableStateFlow<OnlineQuiz?>(null)
    val selectedQuiz: StateFlow<OnlineQuiz?> = _selectedQuiz.asStateFlow()

    private val _quizHistory = repository.getQuizHistory().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    val quizHistory: StateFlow<List<QuizHistoryEntity>> = _quizHistory

    private val _contactStatus = MutableStateFlow<String?>(null)
    val contactStatus: StateFlow<String?> = _contactStatus.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            repository.searchExamResults(query).collect { results ->
                _searchResults.value = results
            }
        }
    }

    fun selectQuiz(quiz: OnlineQuiz?) {
        _selectedQuiz.value = quiz
    }

    fun submitQuiz(quizTitle: String, score: Int, total: Int) {
        viewModelScope.launch {
            repository.saveQuizResult(quizTitle, score, total)
        }
    }

    fun submitContactMessage(name: String, phone: String, message: String) {
        viewModelScope.launch {
            if (name.isNotBlank() && phone.isNotBlank()) {
                repository.saveContactMessage(name, phone, message)
                _contactStatus.value = "Müraciətiniz uğurla göndərildi! Tezliklə sizinlə əlaqə saxlanılacaq."
            } else {
                _contactStatus.value = "Zəhmət olmasa ad və əlaqə nömrəsini daxil edin."
            }
        }
    }

    fun clearContactStatus() {
        _contactStatus.value = null
    }
}
