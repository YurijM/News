package com.mu.news.data.remote.model


import kotlinx.serialization.Serializable

@Serializable
data class NewsResponseDto(
    val articles: List<ArticleDto> = listOf()
)