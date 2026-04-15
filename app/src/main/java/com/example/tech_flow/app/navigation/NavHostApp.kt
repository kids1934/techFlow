package com.example.tech_flow.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tech_flow.core.ui.compose.SipcTopBar
import com.example.tech_flow.feature.Home.ui.TechFlowApp
import com.example.tech_flow.feature.QuestionPage.ui.QuestionPageScreen


@Composable
fun NavHostApp(statusBarHeight: Int){
    val navController = rememberNavController()
    SipcTopBar(statusBarHeight)
    NavHost(
        navController = navController,
        startDestination = Destinations.HomeFrame.route
    ) {
        composable(Destinations.HomeFrame.route) {
            // 屏幕1内容
            TechFlowApp(
                statusBarHeight = statusBarHeight,
                toQuestionDetail = { questionId ->
                    navController.navigate(Destinations.QuestionDetail.createRoute(questionId))
                }
            )
        }
        composable(Destinations.QuestionDetail.route) { entry: NavBackStackEntry ->
            // 从路由参数中获取questionId
            val questionId = entry.arguments?.getString(Destinations.QuestionDetail.QUESTION_ID) ?: ""
            // 将questionId传递给详情页
            QuestionPageScreen(
                statusBarHeight = statusBarHeight,
                questionId = questionId
            )
        }
    }

}