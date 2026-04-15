package com.example.tech_flow.core.ui.compose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun AdvancedPageNavigator(
    currentPage: Int,
    totalPages: Int,
    onPageSelected: (Int) -> Unit
) {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavigationText("上一页", currentPage > 1) {
            if (currentPage > 1) onPageSelected(currentPage - 1)
        }

        val pages = calculatePages(currentPage, totalPages)
        pages.forEach { page ->
            when (page) {
                is PageItem.Page -> {
                    PageBox(page.number, page.number == currentPage) {
                        onPageSelected(page.number)
                    }
                }
                is PageItem.Ellipsis -> {
                    EllipsisBox()
                }
            }
        }

        NavigationText("下一页", currentPage < totalPages) {
            if (currentPage < totalPages) onPageSelected(currentPage + 1)
        }
    }
}

@Composable
fun PageBox(number: Int, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(
                if (isSelected) Color(0xFF005BAC) else Color.Transparent,
                shape = RoundedCornerShape(4.dp)
            )
            .border(
                1.dp,
                if (isSelected) Color(0xFF005BAC) else Color.LightGray,
                shape = RoundedCornerShape(4.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = number.toString(),
            color = if (isSelected) Color.White else Color(0xFF005BAC)
        )
    }
}

@Composable
fun EllipsisBox() {
    Box(modifier = Modifier) {
        Text("...", color = Color.Gray)
    }
}

@Composable
fun NavigationText(text: String, enabled: Boolean, onClick: () -> Unit) {
    Text(
        text = text,
        color = if (enabled) Color(0xFF005BAC) else Color.Gray,
        fontSize = 12.sp,
        modifier = Modifier
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 8.dp, vertical = 8.dp)
    )
}

sealed class PageItem {
    data class Page(val number: Int) : PageItem()
    object Ellipsis : PageItem()
}

fun calculatePages(currentPage: Int, totalPages: Int): List<PageItem> {
    val pages = mutableListOf<PageItem>()

    if (totalPages <= 7) {
        // 展示所有页码
        (1..totalPages).forEach { pages.add(PageItem.Page(it)) }
    } else {
        // Always show first page
        pages.add(PageItem.Page(1))

        if (currentPage > 4) {
            pages.add(PageItem.Ellipsis)
        }

        val start = maxOf(2, currentPage - 1)
        val end = minOf(totalPages - 1, currentPage + 1)

        for (i in start..end) {
            pages.add(PageItem.Page(i))
        }

        if (currentPage < totalPages - 3) {
            pages.add(PageItem.Ellipsis)
        }

        // Always show last page
        pages.add(PageItem.Page(totalPages))
    }

    return pages
}

