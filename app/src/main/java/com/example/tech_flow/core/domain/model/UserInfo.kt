package com.example.tech_flow.core.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserInfo(
    val id: String,
    val username: String,
    val rank: Int,
    @SerialName("display_name")
    val displayName: String,
    val avatar: String,
    val website: String,
    val location: String,
    val language: String,
    val status: String
)