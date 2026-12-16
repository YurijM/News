package com.mu.news.domain.repository

import com.mu.news.domain.entity.Language
import com.mu.news.domain.entity.Setting
import kotlinx.coroutines.flow.Flow

interface SettingRepository {
    fun getSettings(): Flow<Setting>
    suspend fun updateLanguage(language: Language)
    suspend fun updateInterval(minutes: Int)
    suspend fun updateNotificationsEnabled(enabled: Boolean)
    suspend fun updateWifiOnly(wifiOnly: Boolean)
}