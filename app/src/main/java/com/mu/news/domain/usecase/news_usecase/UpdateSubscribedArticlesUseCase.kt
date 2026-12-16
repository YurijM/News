package com.mu.news.domain.usecase.news_usecase

import com.mu.news.domain.repository.NewsRepository
import javax.inject.Inject

class UpdateSubscribedArticlesUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    suspend operator fun invoke() = newsRepository.updateArticlesForAllSubscriptions()
}