@file:OptIn(ExperimentalCoroutinesApi::class)

package com.mu.news.presentation.screen.subscription

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mu.news.domain.entity.Article
import com.mu.news.domain.usecase.news_usecase.AddSubscriptionUseCase
import com.mu.news.domain.usecase.news_usecase.ClearAllArticlesUseCase
import com.mu.news.domain.usecase.news_usecase.GetAllSubscriptionsUseCase
import com.mu.news.domain.usecase.news_usecase.GetArticlesByTopicsUseCase
import com.mu.news.domain.usecase.news_usecase.RemoveSubscriptionUseCase
import com.mu.news.domain.usecase.news_usecase.UpdateSubscribedArticlesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubscriptionViewModel @Inject constructor(
    private val addSubscriptionUseCase: AddSubscriptionUseCase,
    private val clearAllArticlesUseCase: ClearAllArticlesUseCase,
    private val getAllSubscriptionsUseCase: GetAllSubscriptionsUseCase,
    private val getArticlesByTopicsUseCase: GetArticlesByTopicsUseCase,
    private val removeSubscriptionsUseCase: RemoveSubscriptionUseCase,
    private val updateSubscribedArticlesUseCase: UpdateSubscribedArticlesUseCase
): ViewModel() {
    private val _state = MutableStateFlow(SubscriptionState())
    val state = _state.asStateFlow()

    init {
        observeSubscriptions()
        observeSelectedTopics()
    }

    fun processCommand(command: SubscriptionCommand) {
        when(command) {
            SubscriptionCommand.AddSubscription -> {
                viewModelScope.launch {
                    _state.update { previousState ->
                        val topic = state.value.topic.trim()
                        addSubscriptionUseCase(topic)
                        previousState.copy(topic = "")
                    }
                }
            }
            SubscriptionCommand.ClearArticles -> {
                viewModelScope.launch {
                    val topics = state.value.selectedTopic
                    clearAllArticlesUseCase(topics)
                }
            }
            is SubscriptionCommand.InputTopic -> {
                _state.update { previousState ->
                    previousState.copy(topic = command.topic)
                }
            }
            SubscriptionCommand.RefreshData -> {
                viewModelScope.launch {
                    updateSubscribedArticlesUseCase()
                }
            }
            is SubscriptionCommand.RemoveSubscription -> {
                viewModelScope.launch {
                    removeSubscriptionsUseCase(command.topic)
                }
            }
            is SubscriptionCommand.ToggleTopicSelection -> {
                _state.update { previousState ->
                    val subscriptions = previousState.subscriptions.toMutableMap()
                    val isSelected = subscriptions[command.topic] ?: false
                    subscriptions[command.topic] = !isSelected
                    previousState.copy(subscriptions = subscriptions)
                }
            }
        }
    }

    private fun observeSelectedTopics() {
        state.map { it.selectedTopic }
            .distinctUntilChanged()
            .flatMapLatest {
                getArticlesByTopicsUseCase(it)
            }
            .onEach { articles ->
                _state.update { previousState ->
                    previousState.copy(articles = articles)
                }
            }
            .launchIn(viewModelScope)
    }

    private fun observeSubscriptions() {
        getAllSubscriptionsUseCase()
            .onEach { subscriptions ->
                _state.update { previousState ->
                    val updatedTopics = subscriptions.associateWith { topic ->
                        previousState.subscriptions[topic] ?: true
                    }
                    previousState.copy(subscriptions = updatedTopics)
                }
            }.launchIn(viewModelScope)
    }
}

sealed interface SubscriptionCommand {
    data class InputTopic(val topic: String): SubscriptionCommand
    data object AddSubscription: SubscriptionCommand
    data object RefreshData: SubscriptionCommand
    data class ToggleTopicSelection(val topic: String): SubscriptionCommand
    data object ClearArticles: SubscriptionCommand
    data class RemoveSubscription(val topic: String): SubscriptionCommand
}

data class SubscriptionState(
    val topic: String = "",
    val subscriptions: Map<String, Boolean> = mapOf(),
    val articles: List<Article> = listOf()
) {
    val subscribeButtonEnabled: Boolean
        get() = topic.isNotBlank()

    val selectedTopic: List<String>
        get() = subscriptions.filter { it.value }.map { it.key }
}