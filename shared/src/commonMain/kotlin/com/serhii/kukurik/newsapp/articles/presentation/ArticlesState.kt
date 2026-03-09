package com.serhii.kukurik.newsapp.articles.presentation

import com.serhii.kukurik.newsapp.articles.application.Article

data class ArticlesState (
    val articles: List<Article> = listOf(),
    val loading: Boolean = false,
    val error: String? = null
)
