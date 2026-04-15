package com.example.tech_flow.app.navigation



interface Destination {
    val route: String
}

object Destinations {
    object HomeFrame : Destination {
        override val route = "home"
    }

    object QuestionDetail : Destination {
        const val QUESTION_ID = "questionId"
        override val route = "question/{$QUESTION_ID}" // 定义参数占位符
        fun createRoute(questionId: String) = "question/$questionId" // 辅助方法生成带参数的路由
    }
}