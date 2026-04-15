package com.example.tech_flow.feature.Home.ui

import com.example.tech_flow.core.domain.model.QuestionItem

sealed interface QuestionUiState {
    data class Success(
        val questions: List<QuestionItem>,
        val count: Int
    ) : QuestionUiState
    object Error : QuestionUiState
    object Loading : QuestionUiState
}