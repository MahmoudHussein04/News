package com.example.news


import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.news.BuildConfig

interface NewsApiService {
    @GET("v2/everything")
    suspend fun getSportsNews(
        @Query("q") query: String = "sports",
        @Query("apiKey") apiKey: String = BuildConfig.NEWS_API_KEY
    ): Response<NewsResponse>
}

data class NewsResponse(
    @SerializedName("articles")
    val articles: List<NewsData>?
)