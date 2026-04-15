package com.example.tech_flow.app

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tech_flow.app.navigation.NavHostApp
import com.example.tech_flow.feature.Home.ui.TechFlowApp
import com.example.tech_flow.core.ui.theme.TechFlowTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("InternalInsetResource")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var statusBarHeight = 0
        val resourceId = resources.getIdentifier("status_bar_height", "dimen", "android")
        if (resourceId > 0){
            statusBarHeight = resources.getDimensionPixelSize(resourceId)
        }
        enableEdgeToEdge()
        setContent {
            TechFlowTheme {
                NavHostApp(statusBarHeight)
            }
        }
    }
}