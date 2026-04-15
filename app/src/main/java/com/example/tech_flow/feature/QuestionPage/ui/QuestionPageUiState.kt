package com.example.tech_flow.feature.QuestionPage.ui

import com.example.tech_flow.core.domain.model.QuestionDetail

sealed interface QuestionPageUiState {
    data class Success(
        val questionItem: QuestionDetail,
    ) : QuestionPageUiState
    object Error : QuestionPageUiState
    object Loading : QuestionPageUiState
}