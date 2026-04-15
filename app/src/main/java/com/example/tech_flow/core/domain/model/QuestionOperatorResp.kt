package com.example.tech_flow.core.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuestionOperatorResp(
    @SerialName("id") val id: String,
    @SerialName("username") val username: String,
    @SerialName("rank") val rank: Int,
    @SerialName("display_name") val displayName: String,
    @SerialName("status") val status: String
)