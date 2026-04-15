package com.example.tech_flow.core.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuestionItem(
    @SerialName("id") val ID: String,
    @SerialName("created_at") val createdAt: Long,
    @SerialName("title") val title: String,
    @SerialName("url_title") val urlTitle: String,
    @SerialName("description") val description: String,
    @SerialName("pin") val pin: Int,
    @SerialName("show") val show: Int,
    @SerialName("status") val status: Int,
    @SerialName("tags") val tags: List<TagResp>,
    // 统计信息
    @SerialName("view_count") val viewCount: Int,
    @SerialName("unique_view_count") val uniqueViewCount: Int,
    @SerialName("vote_count") val voteCount: Int,
    @SerialName("answer_count") val answerCount: Int,
    @SerialName("collection_count") val collectionCount: Int,
    @SerialName("follow_count") val followCount: Int,
    // 回答信息
    @SerialName("accepted_answer_id") val acceptedAnswerID: String,
    @SerialName("last_answer_id") val lastAnswerID: String,
    // 操作信息
    @SerialName("operated_at") val operatedAt: Long,
    @SerialName("operator") val operator: QuestionOperatorResp,
    @SerialName("operation_type") val operationType: String,
    // 分区信息
    @SerialName("partition") val partition: String
)

@Serializable
data class QuestionPageData(
    @SerialName("count")
    val total: Int,
    @SerialName("list")
    val list: List<QuestionItem>,
    @SerialName("partition")
    val Partition: String,
)

