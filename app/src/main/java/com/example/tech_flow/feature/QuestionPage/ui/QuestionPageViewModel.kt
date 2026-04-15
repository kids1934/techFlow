package com.example.tech_flow.feature.QuestionPage.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tech_flow.core.data.api.MarsApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class QuestionPageViewModel() : ViewModel() {
    private val _questionPageUiState: MutableStateFlow<QuestionPageUiState> =
        MutableStateFlow(QuestionPageUiState.Loading)
    val questionPageUiState: StateFlow<QuestionPageUiState> = _questionPageUiState.asStateFlow()
    private lateinit var questionId: String
    // html头部
    val htmlHeader = """
        <!DOCTYPE html>
        <html lang="en">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title></title>
            <style>
                img{
                    max-width: 100% !important;
                }
                @media (max-width: 600px) {
                    body {
                        width: 100%;
                        overflow-x: hidden;
                    }
                    .container {
                        width: 100% !important;
                        max-width: 100% !important;
                    }
                }
            </style>
        </head>
        <body>
    """.trimIndent()

    // html尾部
    val htmlFooter = """
        </body>
        </html>
    """.trimIndent()

    fun getQuestionItem() {
        Log.d("QuestionPageViewModel", "Fetching question for ID: $questionId")
        viewModelScope.launch {
            _questionPageUiState.value = QuestionPageUiState.Loading
            _questionPageUiState.value = try {
                val questionResult = MarsApi.retrofitService.getQuestionItem(questionId)
                QuestionPageUiState.Success(questionResult.data)
            } catch (e: IOException) {
                Log.e("QuestionPageViewModel", "IOException: ${e.message}")
                QuestionPageUiState.Error
            } catch (e: HttpException) {
                Log.e("QuestionPageViewModel", "HttpException: ${e.message}")
                QuestionPageUiState.Error
            } catch (e: Exception) {
                Log.e("QuestionPageViewModel", "Other Exception: ${e.message}")
                QuestionPageUiState.Error
            }
        }
    }

    fun setQuestionId(id: String){
        questionId = id
    }
}