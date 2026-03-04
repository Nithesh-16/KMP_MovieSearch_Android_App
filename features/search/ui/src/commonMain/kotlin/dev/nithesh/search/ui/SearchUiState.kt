package dev.nithesh.search.ui

import dev.nithesh.search.domain.model.Movie

data class SearchUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val data: List<Movie>? = null

    )
