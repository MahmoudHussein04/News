package com.example.news

import com.google.gson.annotations.SerializedName

data class NewsData(
    @SerializedName("title")
    val title: String?=null,

    @SerializedName("urlToImage")
    val image: String?=null,

    @SerializedName("url")
    val url: String?=null,

    @SerializedName("publishedAt")
    val publishedAt: String?=null,

    @SerializedName("source")
    val source: Source?=null
)

data class Source(
    @SerializedName("name")
    val name: String?=null

)