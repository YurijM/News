package com.mu.news.domain.usecase.news_usecase

import com.mu.news.domain.repository.NewsRepository
import javax.inject.Inject

class UpdateArticlesForTopicUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    suspend operator fun invoke(topic: String) = newsRepository.updateArticlesForTopic(topic)
}