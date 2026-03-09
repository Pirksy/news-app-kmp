package com.serhii.kukurik.newsapp.articles.di

import com.serhii.kukurik.newsapp.articles.data.ArticlesDataSource
import com.serhii.kukurik.newsapp.articles.data.ArticlesRepository
import com.serhii.kukurik.newsapp.articles.data.ArticlesService
import com.serhii.kukurik.newsapp.articles.application.ArticlesUseCase
import com.serhii.kukurik.newsapp.articles.presentation.ArticlesViewModel
import org.koin.dsl.module

val articlesModule = module {

    single<ArticlesService> { ArticlesService(get()) }
    single<ArticlesUseCase> { ArticlesUseCase(get()) }
    single<ArticlesViewModel> { ArticlesViewModel(get()) }
    single<ArticlesDataSource> { ArticlesDataSource(get()) }
    single<ArticlesRepository> { ArticlesRepository(get(), get()) }
}