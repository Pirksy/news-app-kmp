package com.serhii.kukurik.newsapp.sources.presentation

import com.serhii.kukurik.newsapp.sources.application.Source

data class SourcesState (
    val sources: List<Source>,
    val loading: Boolean = false,
    val error: String? = null
)
