package com.mu.news.data.mapper

import com.mu.news.data.local.model.ArticleDbModel
import com.mu.news.data.remote.model.NewsResponseDto
import com.mu.news.domain.entity.Article
import com.mu.news.domain.entity.Interval
import java.text.SimpleDateFormat
import java.util.Locale

private fun String.toTimestamp(): Long {
    val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
    return formatter.parse(this)?.time ?: System.currentTimeMillis()
}

fun NewsResponseDto.toDbModel(topic: String): List<ArticleDbModel> {
    return articles.map {
        ArticleDbModel(
            title = it.title,
            description = it.description,
            imageUrl = it.urlToImage,
            sourceName = it.source.name,
            sourceUrl = it.url,
            publishedAt = it.publishedAt.toTimestamp(),
            topic = topic
        )
    }
}

fun List<ArticleDbModel>.toEntities(): List<Article> {
    return map {
        Article(
            title = it.title,
            description = it.description,
            imageUrl = it.imageUrl,
            sourceName = it.sourceName,
            sourceUrl = it.sourceUrl,
            publishedAt = it.publishedAt
        )
    }.distinct()
}

fun Int.toInterval(): Interval {
    return Interval.entries.first { it.minutes == this }
}