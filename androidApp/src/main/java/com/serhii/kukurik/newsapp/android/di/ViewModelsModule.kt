package com.serhii.kukurik.newsapp.android.di

import com.serhii.kukurik.newsapp.articles.presentation.ArticlesViewModel
import com.serhii.kukurik.newsapp.sources.presentation.SourcesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelsModule = module {

    viewModel { ArticlesViewModel(get()) }
    viewModel { SourcesViewModel(get()) }
}