package com.mu.news.data.remote


import kotlinx.serialization.Serializable

@Serializable
data class NewsResponseDto(
    val articles: List<ArticleDto> = listOf()
)