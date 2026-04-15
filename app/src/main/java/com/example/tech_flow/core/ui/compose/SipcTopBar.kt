package com.example.tech_flow.core.ui.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SipcTopBar(statusBarHeight: Int){
    TopAppBar(
        statusBarHeight,
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = null,
                modifier = Modifier.weight(0.1f).clickable{},
                tint = Color.Gray
            )
            Text(
                text = "SIPC TechFlow",
                color = Color.White,
                modifier = Modifier.weight(0.5f),
                fontSize = 20.sp
            )
            Text(
                text = "登录",
                modifier = Modifier
                    .padding(end = 4.dp)
                    .weight(0.1f)
                    .clip(RoundedCornerShape(4.dp))
                    .clickable{},
                color = Color.White,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = {},
                modifier = Modifier
                    .padding(horizontal = 2.dp)
                    .height(24.dp)
//                    .padding(vertical = 12.dp)
                    .weight(0.1f)
                    .padding(end = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(4.dp),
                contentPadding = PaddingValues(0.dp)
            ){
                Box(
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        text = "注册",
                        color = Color.Black,
                        fontSize = 14.sp,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun SipcTopBarPreView(){
    SipcTopBar(statusBarHeight = 50)
}