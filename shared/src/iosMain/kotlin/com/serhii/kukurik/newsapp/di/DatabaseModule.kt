package com.serhii.kukurik.newsapp.di

import app.cash.sqldelight.db.SqlDriver
import com.serhii.kukurik.newsapp.db.DatabaseDriverFactory
import org.koin.dsl.module
import com.serhii.kukurik.newsapp.db.NewsAppDatabase

val databaseModule = module {

    single<SqlDriver> { DatabaseDriverFactory().createDriver() }

    single<NewsAppDatabase> { NewsAppDatabase(get()) }
}