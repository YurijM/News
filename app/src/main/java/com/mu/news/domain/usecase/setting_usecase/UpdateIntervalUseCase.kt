package com.mu.news.domain.usecase.setting_usecase

import com.mu.news.domain.entity.Interval
import com.mu.news.domain.repository.SettingRepository
import javax.inject.Inject

class UpdateIntervalUseCase @Inject constructor(
    private val settingRepository: SettingRepository
) {
    suspend operator fun invoke(interval: Interval) = settingRepository.updateInterval(interval.minutes)
}