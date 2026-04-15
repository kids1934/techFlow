package com.example.tech_flow.feature.Home.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tech_flow.core.data.api.MarsApi
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class QuestionViewModel : ViewModel() {
    var questionListUiState: QuestionUiState by mutableStateOf(QuestionUiState.Loading)
        private set
    private var questionPage: Int = 1
    private var order: String = "newest"
    var selectedTabIndex by mutableStateOf(0)
        private set

    fun setSelectedTab(index: Int) {
        selectedTabIndex = index
    }

    fun getSelectedTab(): Int{
        return selectedTabIndex
    }

    fun getQuestionList() {
        viewModelScope.launch {
            questionListUiState = QuestionUiState.Loading
            questionListUiState = try {
                val listResult = MarsApi.retrofitService.getQuestionList(page = questionPage, order = order)
                QuestionUiState.Success(
                    listResult.data.list, listResult.data.total
                )
            } catch (e: IOException) {
                QuestionUiState.Error
            } catch (e: HttpException) {
                QuestionUiState.Error
            }
        }
    }

    fun setQuestionPage(page: Int) {
        questionPage = page
    }

    fun getQuestionPage(): Int{
        return questionPage
    }

    fun setOrder(o: String){
        order = o
    }
}
