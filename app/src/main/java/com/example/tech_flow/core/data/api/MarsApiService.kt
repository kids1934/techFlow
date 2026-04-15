/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.tech_flow.core.data.api

import com.example.tech_flow.core.domain.model.CommonResp
import com.example.tech_flow.core.domain.model.QuestionDetail
import com.example.tech_flow.core.domain.model.QuestionPageData
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query

private const val BASE_URL =
    "https://answer.sipc115.com/answer/api/v1/"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()


interface QuestionApiService {
    @GET("question/page")
    suspend fun getQuestionList(
        @Query("page_size") pageSize: Int = 20,
        @Query("page") page: Int = 1,
        @Query("order") order: String = "newest"
    ): CommonResp<QuestionPageData>
    @GET("question/info")
    suspend fun getQuestionItem(@Query("id") id: String): CommonResp<QuestionDetail>
}

object MarsApi {
    val retrofitService: QuestionApiService by lazy {
        retrofit.create(QuestionApiService::class.java)
    }
}
