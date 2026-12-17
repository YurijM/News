package com.mu.news.domain.mapper

import com.mu.news.domain.entity.RefreshConfig
import com.mu.news.domain.entity.Setting

fun Setting.toRefreshConfig(): RefreshConfig {
    return RefreshConfig(
        language = language,
        interval = interval,
        wifiOnly = wifiOnly
    )
}