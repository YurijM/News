package com.mu.news.domain.usecase.setting_usecase

import com.mu.news.domain.entity.Language
import com.mu.news.domain.repository.SettingRepository
import javax.inject.Inject

class UpdateLanguageUseCase @Inject constructor(
    private val settingRepository: SettingRepository
) {
    suspend operator fun invoke(language: Language) = settingRepository.updateLanguage(language)
}