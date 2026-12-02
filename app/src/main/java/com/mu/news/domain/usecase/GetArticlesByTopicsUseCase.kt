package com.mu.news.domain.usecase

import com.mu.news.domain.repository.NewsRepository
import javax.inject.Inject

class GetArticlesByTopicsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke(topics: List<String>) = repository.getArticlesByTopics(topics)
}