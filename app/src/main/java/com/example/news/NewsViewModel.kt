package com.example.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface NewsUiState {
    object Loading : NewsUiState
    data class Success(val articles: List<NewsData>) : NewsUiState
    data class Error(val message: String) : NewsUiState
    object Empty : NewsUiState
}

class NewsViewModel : ViewModel() {

    private val uiStateFlow = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = uiStateFlow.asStateFlow()

    init {
        fetchNews()
    }

    fun fetchNews() {
        uiStateFlow.value = NewsUiState.Loading
        viewModelScope.launch {

            try {
                val response = RetrofitClient.apiService.getSportsNews()
                if (response.isSuccessful) {
                    val articles = response.body()?.articles
                    if (articles.isNullOrEmpty()) {
                        uiStateFlow.value = NewsUiState.Empty
                    } else {
                        uiStateFlow.value = NewsUiState.Success(articles)
                    }

                } else {
                    uiStateFlow.value = NewsUiState.Error("Server Error , Please Try Again Later")
                }
            } catch (e: IOException) {
                uiStateFlow.value = NewsUiState.Error("NO INTERNET CONNECTION")
            } catch (e: Exception) {
                uiStateFlow.value = NewsUiState.Error("An Unexpected Error ${e.localizedMessage}")
            }
        }
    }
}