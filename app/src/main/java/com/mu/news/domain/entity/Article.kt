package com.mu.news.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class Article(
    val title: String,
    val description: String,
    val imageUrl: String?,
    val sourceName: String,
    val sourceUrl: String,
    val publishedAt: String
)
