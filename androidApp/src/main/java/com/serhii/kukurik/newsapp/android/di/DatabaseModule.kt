package com.serhii.kukurik.newsapp.android.di

import app.cash.sqldelight.db.SqlDriver
import com.serhii.kukurik.newsapp.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import com.serhii.kukurik.newsapp.db.NewsAppDatabase

val databaseModule = module {

    single<SqlDriver> { DatabaseDriverFactory(androidContext()).createDriver() }

    single<NewsAppDatabase> { NewsAppDatabase(get()) }
}