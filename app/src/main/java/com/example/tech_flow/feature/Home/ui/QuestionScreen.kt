package com.example.tech_flow.feature.Home.ui


import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tech_flow.core.domain.model.QuestionItem
import com.example.tech_flow.R
import com.example.tech_flow.core.ui.compose.AdvancedPageNavigator
import com.example.tech_flow.core.ui.compose.ErrorScreen
import com.example.tech_flow.core.ui.compose.LoadingScreen
import com.example.tech_flow.core.ui.compose.QuestionCard
import com.example.tech_flow.core.ui.compose.SipcTopBar
import com.example.tech_flow.core.ui.compose.TopAppBar
import com.example.tech_flow.core.ui.compose.appBarHeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TechFlowApp(
    statusBarHeight: Int,
    toQuestionDetail: (String) -> Unit,
) {
    val questionViewModel: QuestionViewModel = viewModel()
    LaunchedEffect(questionViewModel) {
        questionViewModel.getQuestionList()
    }
    HomeScreen(
        questionViewModel = questionViewModel,
        statusBarHeight = statusBarHeight,
        retryAction = questionViewModel::getQuestionList,
        toQuestionDetail = toQuestionDetail
    )
}

@Composable
fun HomeScreen(
    questionViewModel: QuestionViewModel,
    modifier: Modifier = Modifier,
    retryAction: () -> Unit,
    statusBarHeight: Int,
    toQuestionDetail: (String) -> Unit,
) {
    val questionUiState = questionViewModel.questionListUiState
    when (questionUiState) {
        is QuestionUiState.Loading -> LoadingScreen(statusBarHeight = statusBarHeight)
        is QuestionUiState.Success -> ResultScreen(
            questionViewModel = questionViewModel,
            questions = questionUiState.questions,
            statusBarHeight = statusBarHeight,
            toQuestionDetail = toQuestionDetail,
            count = questionUiState.count
        )
        is QuestionUiState.Error -> ErrorScreen( retryAction = retryAction, statusBarHeight = statusBarHeight)
    }
}

@SuppressLint("UnrememberedMutableState")
@Composable
fun ResultScreen(
    questionViewModel: QuestionViewModel,
    questions: List<QuestionItem>,
    statusBarHeight: Int,
    toQuestionDetail: (String)-> Unit,
    count: Int
) {
    val statusBarHeightDp = with(LocalDensity.current) {
        statusBarHeight.toDp()
    }
    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    val currentPage = questionViewModel.getQuestionPage()
    val selectedTabIndex = questionViewModel.getSelectedTab()
    LazyColumn (modifier = Modifier.padding(top = appBarHeight + statusBarHeightDp)){
        item {
            Row(
                modifier = Modifier.fillMaxWidth().height(60.dp).background(Color.White),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
            ) {
                val tabs = listOf(
                    "最新" to "newest",
                    "热门" to "hot",
                    "未回答" to "unanswered"
                )
                Text(
                    text = "全部问题",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    modifier = Modifier.padding(start = 20.dp).weight(0.6f)
                )
                Row(
                    modifier = Modifier.weight(0.4f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    tabs.forEachIndexed { index, (label, value) ->
                        Button(
                            onClick = {
                                questionViewModel.setSelectedTab(index)
                                questionViewModel.setOrder(value)
                                questionViewModel.getQuestionList()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (index == selectedTabIndex) Color.Gray else Color.LightGray,
                                contentColor = Color.White
                            ),
                            shape = RectangleShape,
                            modifier = Modifier.height(20.dp).width(35.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = label,
                                fontWeight = if (index == selectedTabIndex) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 8.sp
                            )
                        }
                    }
                }
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 6.dp))
        }
        items(questions) { it->
            QuestionCard(
                item = it,
                screenHeight = screenHeight,
                toQuestionDetail = toQuestionDetail,
            )
        }
        item{
            AdvancedPageNavigator(
                currentPage = currentPage,
                totalPages = count/20 + 1,
                onPageSelected = {
                    questionViewModel.setQuestionPage(it)      // 👈 更新页码
                    questionViewModel.getQuestionList()
                }
            )
        }
    }
}