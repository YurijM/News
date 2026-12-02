package com.mu.news.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class ArticleDto(
    val title: String = "",
    val description: String? = "",
    val url: String = "",
    val urlToImage: String? = "",
    val publishedAt: String = "",
    val source: SourceDto = SourceDto(),
)
