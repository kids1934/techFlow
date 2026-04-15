package com.example.tech_flow.core.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TagResp(
    @SerialName("slug_name") val slugName: String,
    @SerialName("display_name") val displayName: String,
    @SerialName("main_tag_slug_name") val mainTagSlugName: String,
    @SerialName("recommend") val recommend: Boolean,
    @SerialName("reserved") val reserved: Boolean
)