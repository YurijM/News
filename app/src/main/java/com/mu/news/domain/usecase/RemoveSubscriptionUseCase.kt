package com.mu.news.domain.usecase

import com.mu.news.domain.repository.NewsRepository
import javax.inject.Inject

class RemoveSubscriptionUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(topic: String) = repository.removeSubscription(topic)
}