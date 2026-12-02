package com.mu.news.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.IGNORE
import androidx.room.Query
import androidx.room.Transaction
import com.mu.news.data.local.model.ArticleDbModel
import com.mu.news.data.local.model.SubscriptionDbModel
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM subscriptions " +
            "ORDER BY topic")
    fun getSubscriptions(): Flow<List<String>>

    @Insert(onConflict = IGNORE)
    suspend fun addSubscription(subscription: SubscriptionDbModel)

    @Transaction
    @Delete
    suspend fun removeSubscription(subscription: SubscriptionDbModel)

    @Query("SELECT * from articles " +
            "WHERE topic IN (:topics) " +
            "ORDER BY publishedAt DESC")
    fun getArticlesByTopics(topics: List<String>): Flow<List<ArticleDbModel>>

    @Insert(onConflict = IGNORE)
    suspend fun addArticles(articles: List<ArticleDbModel>)

    @Query("DELETE FROM articles " +
            "WHERE topic IN (:topics)")
    suspend fun removeArticlesForSubscriptions(topics: List<String>)
}