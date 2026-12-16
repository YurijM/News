package com.mu.news.domain.usecase.setting_usecase

import com.mu.news.domain.repository.SettingRepository
import javax.inject.Inject

class UpdateWifiOnlyUseCase @Inject constructor(
    private val settingRepository: SettingRepository
) {
    suspend operator fun invoke(wifiOnly: Boolean) = settingRepository.updateWifiOnly(wifiOnly)
}