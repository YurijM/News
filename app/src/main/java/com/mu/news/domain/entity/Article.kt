package com.mu.news.domain.entity

data class Article(
    val title: String,
    val description: String,
    val imageUrl: String?,
    val sourceName: String,
    val sourceUrl: String,
    val publishedAt: String
)
