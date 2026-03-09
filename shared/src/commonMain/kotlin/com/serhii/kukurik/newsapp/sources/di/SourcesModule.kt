package com.serhii.kukurik.newsapp.sources.di

import org.koin.dsl.module
import com.serhii.kukurik.newsapp.sources.data.SourcesDataSource
import com.serhii.kukurik.newsapp.sources.data.SourcesRepository
import com.serhii.kukurik.newsapp.sources.data.SourcesService
import com.serhii.kukurik.newsapp.sources.application.SourcesUseCase
import com.serhii.kukurik.newsapp.sources.presentation.SourcesViewModel

val sourcesModule = module {

    single<SourcesService> { SourcesService(get()) }
    single<SourcesUseCase> { SourcesUseCase(get()) }
    single<SourcesDataSource> { SourcesDataSource(get()) }
    single<SourcesRepository> { SourcesRepository(get(), get()) }
    single<SourcesViewModel> { SourcesViewModel(get()) }
}
