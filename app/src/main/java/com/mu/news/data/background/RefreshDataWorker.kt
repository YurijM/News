package com.mu.news.data.background

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.mu.news.domain.usecase.news_usecase.UpdateSubscribedArticlesUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class RefreshDataWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParameters: WorkerParameters,
    private val updateSubscribedArticlesUseCase: UpdateSubscribedArticlesUseCase,
    private val notificationHelper: NotificationHelper
): CoroutineWorker(context, workerParameters) {
    override suspend fun doWork(): Result {
        Log.d("News", "RefreshDataWorker Start")
        updateSubscribedArticlesUseCase()
        Log.d("News", "RefreshDataWorker Finish")

        notificationHelper.showNewArticlesNotification(listOf("A", "B", "C"))

        return Result.success()
    }

}