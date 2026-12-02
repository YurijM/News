package com.mu.news.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mu.news.data.local.dao.NewsDao
import com.mu.news.data.local.model.ArticleDbModel
import com.mu.news.data.local.model.SubscriptionDbModel

@Database(
    entities = [
        SubscriptionDbModel:: class,
        ArticleDbModel:: class
    ],
    version = 1,
    exportSchema = false
)
abstract class NewsDatabase: RoomDatabase() {
    abstract fun newsDao(): NewsDao
}