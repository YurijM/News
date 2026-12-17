package com.mu.news.domain.usecase.news_usecase

import com.mu.news.domain.mapper.toRefreshConfig
import com.mu.news.domain.repository.NewsRepository
import com.mu.news.domain.repository.SettingRepository
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class StartRefreshDataUseCase @Inject constructor(
    private val newsRepository: NewsRepository,
    private val settingRepository: SettingRepository
) {
    suspend operator fun invoke() {
        settingRepository.getSettings()
            .map { it.toRefreshConfig() }
            .distinctUntilChanged()
            .onEach {
                newsRepository.startBackgroundRefresh(it)
            }
            .collect()
    }
}