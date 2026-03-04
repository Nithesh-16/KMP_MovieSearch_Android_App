package dev.nithesh.details.ui

import dev.nithesh.details.domain.model.MovieDetails

data class DetailsUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val movieDetails: MovieDetails? = null
)
