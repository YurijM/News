package com.mu.news.domain.usecase.setting_usecase

import com.mu.news.domain.repository.SettingRepository
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val settingRepository: SettingRepository
) {
    operator fun invoke() = settingRepository.getSettings()
}