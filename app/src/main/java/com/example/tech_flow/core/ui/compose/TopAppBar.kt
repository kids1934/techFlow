package com.example.tech_flow.core.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tech_flow.core.ui.theme.Blue200
import com.example.tech_flow.core.ui.theme.Blue700

// 标题栏高度
val appBarHeight = 56.dp

@Composable
fun TopAppBar(statusBarHeight: Int, modifier: Modifier = Modifier,content: @Composable () -> Unit) {
    // 将状态栏高度 px 转 dp
    val statusBarHeightDp = with(LocalDensity.current) {
        statusBarHeight.toDp()
    }
    Row(
        modifier = Modifier
            .background(
                Brush.linearGradient(
                    listOf(Blue700, Blue200)
                )
            )
            .fillMaxWidth()
            .height(appBarHeight + statusBarHeightDp)
            .padding(top = statusBarHeightDp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        content()
    }
}


@Preview
@Composable
fun TopAppBarPreview() {
    TopAppBar(30) {
        Text("标题")
    }
}