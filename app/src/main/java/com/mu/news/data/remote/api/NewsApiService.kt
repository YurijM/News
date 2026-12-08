package com.mu.news.data.remote.api

import com.mu.news.data.remote.model.NewsResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("/v2/everything?apiKey=190609414eba497db04d5f55533d0010")
    suspend fun loadArticles(
        @Query("q") topic: String,
        @Query("pageSize") size: String = "25"
    ): NewsResponseDto
}