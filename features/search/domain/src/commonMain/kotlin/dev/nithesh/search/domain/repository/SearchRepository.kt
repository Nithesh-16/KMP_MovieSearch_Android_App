package dev.nithesh.search.domain.repository

import dev.nithesh.search.domain.model.Movie

interface SearchRepository {
    suspend fun search(q: String): Result<List<Movie>>
}