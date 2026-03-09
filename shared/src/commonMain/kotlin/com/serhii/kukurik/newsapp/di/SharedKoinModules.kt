package com.serhii.kukurik.newsapp.di

import com.serhii.kukurik.newsapp.articles.di.articlesModule
import com.serhii.kukurik.newsapp.sources.di.sourcesModule

val sharedKoinModules = listOf(
    articlesModule,
    sourcesModule,
    networkModule,
)