package com.example.tech_flow.core.ui.compose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.BaselineShift.Companion.Subscript
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tech_flow.R
import com.example.tech_flow.core.domain.model.QuestionItem
import com.example.tech_flow.core.domain.model.QuestionOperatorResp
import com.example.tech_flow.core.domain.model.TagResp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatLongToDateLegacy(timestamp: Long): String {
    val sdf = SimpleDateFormat("M月d日", Locale.CHINA)
    return sdf.format(Date(timestamp))
}

@Composable
fun QuestionCard(
    item: QuestionItem,
    screenHeight: Dp,
    toQuestionDetail: (String)-> Unit,
){
    Card(
        modifier = Modifier
            .padding(horizontal = 6.dp)
            .fillMaxWidth()
            .height(screenHeight / 6)
            .clickable { toQuestionDetail.invoke(item.ID) },
        shape = RectangleShape,
        colors = CardDefaults.cardColors(containerColor = Color.White),
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (item.pin == 2) {
                    Icon(
                        painter = painterResource(R.drawable.pin),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    lineHeight = 18.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.offset(y = 4.dp)
            ) {
                Text(
                    text = item.operator.displayName,
                    color = Color.Blue,
                    fontSize = 10.sp,
                    modifier = Modifier.clickable { }
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "提问于${formatLongToDateLegacy(item.createdAt)}",
                    color = Color.Gray.copy(alpha = 0.5f),
                    fontSize = 10.sp
                )
            }
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ThumbUp, null, tint = Color.Gray, modifier = Modifier.size(10.dp))
                Text(" ${item.voteCount}个点赞", fontSize = 10.sp, color = Color.Gray.copy(alpha = 0.7f))
                Text(" 💬 ${item.answerCount}个回答", fontSize = 10.sp, color = Color.Gray.copy(alpha = 0.7f))
                Text(" 👁️ ${item.viewCount}次浏览", fontSize = 10.sp, color = Color.Gray.copy(alpha = 0.7f))
            }

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                item.tags.forEach {
                    Button(
                        modifier = Modifier,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Gray.copy(alpha = 0.3f),
                            contentColor = Color.DarkGray
                        ),
                        onClick = {},
                        contentPadding = PaddingValues(0.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = it.displayName,
                                fontSize = 9.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.offset(y = (-3).dp)
                            )
                        }
                    }
                }
            }
        }
    }
    HorizontalDivider(modifier = Modifier.padding(horizontal = 6.dp))
}

@Preview
@Composable
fun QuestionCardPreView(){
    QuestionCard(
        item = QuestionItem(
            ID = "10010000000000696",
            createdAt = 1745329014,
            title = "\uD83D\uDE80 欢迎加入「TechFlow学术问答社区」",
            urlTitle = "huan-ying-jia-ru-xue-shu-wen-da-she-qu",
            description = "1、产品介绍 本平台致力于帮助大家去解决日常学习中遇到的学术问题，无论是高数难题、编程难题、个人规划问题...都可以在本平台中进行提问，平台会根据策略推送给相关同学以给予解答。 2、功能使用 关于本平台的使用请参考下面这个文档： [TechFlow学术讨论平台-使用手册 3、意见反馈 如发现任何BUG或使用起来不满意的地方都可以在我们的用户交流群（QQ群号：1033989162）里提出，或者通过以下链接留下你的宝贵意见：→点我跳转意见收集箱链接←] 4、关于我们 开发团队SI...",
            pin = 2,
            show = 1,
            status = 1,
            tags = listOf(TagResp(
                slugName = "其他_deepseek",
                displayName = "其他",
                mainTagSlugName = "",
                recommend = false,
                reserved = false
            )),
            viewCount = 547,
            uniqueViewCount = 0,
            voteCount = 5,
            answerCount = 7,
            collectionCount = 2,
            followCount = 0,
            acceptedAnswerID = "0",
            lastAnswerID = "10020000000000815",
            operatedAt = 1745329014,
            operator = QuestionOperatorResp(
                id = "3",
                username = "fourth",
                rank = 141,
                displayName = "fourth",
                status = "normal"
            ),
            operationType = "asked",
            partition = "",
        ),
        screenHeight = 500.dp,
        toQuestionDetail = {
            "10010000000000696"
        }
    )
}