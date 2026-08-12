package com.example.news


import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("v2/everything")

    suspend fun getSportsNews(
        @Query("q") query: String = "sports",
        @Query("apiKey") apiKey: String = "a0ff172bcdb54d7e8978985797b39f6e"
    ): Response<NewsResponse>
}

data class NewsResponse(
    @SerializedName("articles")
    val articles: List<NewsData>?
)