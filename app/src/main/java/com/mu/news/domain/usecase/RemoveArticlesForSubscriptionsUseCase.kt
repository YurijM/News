package com.mu.news.domain.usecase

import com.mu.news.domain.repository.NewsRepository
import javax.inject.Inject

class RemoveArticlesForSubscriptionsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(topics: List<String>) = repository.removeArticlesForSubscriptions(topics)
}