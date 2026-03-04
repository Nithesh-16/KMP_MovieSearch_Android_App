package dev.nithesh.details.domain.repository

import dev.nithesh.details.domain.model.MovieDetails

interface DetailsRepository {

    suspend fun getMovieDetails(id: String): Result<MovieDetails>



}