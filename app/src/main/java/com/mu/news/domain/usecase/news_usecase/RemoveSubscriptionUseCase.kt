package com.mu.news.domain.usecase.news_usecase

import com.mu.news.domain.repository.NewsRepository
import javax.inject.Inject

class RemoveSubscriptionUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    suspend operator fun invoke(topic: String) = newsRepository.removeSubscription(topic)
}