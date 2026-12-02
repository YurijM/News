package com.mu.news.domain.repository

import com.mu.news.domain.entity.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getSubscriptions(): Flow<List<String>>
    fun getArticlesByTopics(topics: List<String>): Flow<List<Article>>
    suspend fun addSubscription(topic: String)
    suspend fun removeSubscription(topic: String)
    suspend fun removeArticlesForSubscriptions(topics: List<String>)
    suspend fun updateArticlesForTopic(topic: String)
    suspend fun updateSubscribedArticles()
}