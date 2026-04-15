package com.example.tech_flow.core.ui.compose

import android.annotation.SuppressLint
import android.os.Build
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView


@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebView(
    modifier: Modifier = Modifier,
    state: WebViewState
){
    AndroidView(
        factory = { context ->
            WebView(context)
        },
        modifier = modifier
    ){ view ->
        when(val content = state.content){
            is WebContent.Url ->{
                val url = content.url
                if(url.isNotEmpty() && url != view.url){
                    view.loadUrl(content.url)
                }
            }
            is WebContent.Data ->{
                view.loadDataWithBaseURL(
                    content.baseurl,
                    content.data,
                    null,
                    "utf-8",
                    null
                )
            }
        }
    }
}

sealed class WebContent(){
    data class Url(val url: String): WebContent()
    data class Data(val data: String, val baseurl: String? = null): WebContent()
}

class WebViewState(webContent: WebContent){
    var content by mutableStateOf(webContent)
    var pageTitle: String? by mutableStateOf(null)
}

@Composable
fun rememberWebViewState(url: String) = remember(key1 = url) {
    WebViewState(WebContent.Url(url))
}

@Composable
fun rememberWebViewState(data: String, baseurl: String? = null) = remember(key1 = data, key2 = baseurl) {
    WebViewState(WebContent.Data(data, baseurl))
}