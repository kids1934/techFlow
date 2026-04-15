package com.example.tech_flow.feature.QuestionPage.ui

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tech_flow.core.domain.model.QuestionDetail
import com.example.tech_flow.core.ui.compose.ErrorScreen
import com.example.tech_flow.core.ui.compose.LoadingScreen
import androidx.compose.ui.platform.LocalDensity
import com.example.tech_flow.core.ui.compose.WebView
import com.example.tech_flow.core.ui.compose.appBarHeight
import com.example.tech_flow.core.ui.compose.rememberWebViewState


@Composable
fun QuestionPageScreen(
    questionId: String,
    statusBarHeight: Int,
    viewModel: QuestionPageViewModel = viewModel(),
) {
    LaunchedEffect(key1 = questionId) {
        viewModel.setQuestionId(questionId)
        viewModel.getQuestionItem()
    }
    viewModel.questionPageUiState.collectAsState().value.let{ state ->
        when (state) {
            is QuestionPageUiState.Loading -> {
                LoadingScreen(statusBarHeight = statusBarHeight)
            }
            is QuestionPageUiState.Success -> {
                QuestionDetailContent(questionItem = state.questionItem, statusBarHeight = statusBarHeight, viewModel = viewModel)
            }
            is QuestionPageUiState.Error -> {
                ErrorScreen( retryAction = { viewModel.getQuestionItem() }, statusBarHeight = statusBarHeight)
            }
        }
    }
}


@Composable
fun QuestionDetailContent(
    questionItem: QuestionDetail,
    statusBarHeight: Int,
    viewModel: QuestionPageViewModel
){
    val statusBarHeightDp = with(LocalDensity.current) {
        statusBarHeight.toDp()
    }
    val webViewStatus = rememberWebViewState(data = viewModel.htmlHeader + questionItem.html + viewModel.htmlFooter)
    WebView(
        modifier = Modifier.padding(top = appBarHeight + statusBarHeightDp),
        state = webViewStatus
    )
}