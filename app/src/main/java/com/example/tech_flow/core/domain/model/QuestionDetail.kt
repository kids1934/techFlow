package com.example.tech_flow.core.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuestionDetail(
    val id: String,
    val title: String,
    @SerialName("url_title")
    val urlTitle: String,
    val content: String,
    val html: String,
    val description: String,
    val tags: List<TagResp>,
    @SerialName("view_count")
    val viewCount: Int,
    @SerialName("unique_view_count")
    val uniqueViewCount: Int,
    @SerialName("vote_count")
    val voteCount: Int,
    @SerialName("answer_count")
    val answerCount: Int,
    @SerialName("collection_count")
    val collectionCount: Int,
    @SerialName("follow_count")
    val followCount: Int,
    @SerialName("accepted_answer_id")
    val acceptedAnswerId: String,
    @SerialName("last_answer_id")
    val lastAnswerId: String,
    @SerialName("create_time")
    val createTime: Long,
    @SerialName("update_time")
    val updateTime: Long,
    @SerialName("edit_time")
    val editTime: Long,
    val pin: Int,
    val show: Int,
    val status: Int,
    @SerialName("user_info")
    val userInfo: UserInfo,
    @SerialName("update_user_info")
    val updateUserInfo: UserInfo? = null,
    @SerialName("last_answered_user_info")
    val lastAnsweredUserInfo: UserInfo? = null,
    val answered: Boolean,
    @SerialName("first_answer_id")
    val firstAnswerId: String,
    val collected: Boolean,
    @SerialName("vote_status")
    val voteStatus: String,
    @SerialName("is_followed")
    val isFollowed: Boolean,
    val partition: String,
    @SerialName("member_actions")
    val memberActions: List<Action>,
    @SerialName("extends_actions")
    val extendsActions: List<Action>
)

@Serializable
data class Action(
    val action: String,
    val name: String,
    val type: String
)