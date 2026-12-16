package com.mu.news.domain.usecase.news_usecase

import com.mu.news.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllSubscriptionsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(): Flow<List<String>> {
        return newsRepository.getAllSubscriptions()
    }
}