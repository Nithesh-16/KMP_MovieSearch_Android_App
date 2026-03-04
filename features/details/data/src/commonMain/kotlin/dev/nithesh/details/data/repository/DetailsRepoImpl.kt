package dev.nithesh.details.data.repository

import dev.Nithesh.CoreNetwork.service.MovieApiService
import dev.nithesh.details.domain.model.MovieDetails
import dev.nithesh.details.domain.repository.DetailsRepository

class DetailsRepoImpl(private val service: MovieApiService) : DetailsRepository{

    override suspend fun getMovieDetails(id: String): Result<MovieDetails> {
        return service.getMovieDetails(id).map { data ->
            MovieDetails(
                id = data.id.toString(),
                title = data.title,
                overview = data.overview,
                imageUrl = buildImageUrl(data.poster_path ?: "")
            )
    }
    }
    private fun buildImageUrl(path: String): String {
        return if (path.isEmpty())  "" else "http://image.tmdb.org/t/p/w500$path"
    }
}