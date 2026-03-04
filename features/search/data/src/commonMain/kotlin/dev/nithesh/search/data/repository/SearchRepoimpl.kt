package dev.nithesh.search.data.repository

import dev.Nithesh.CoreNetwork.service.MovieApiService
import dev.nithesh.search.domain.model.Movie
import dev.nithesh.search.domain.repository.SearchRepository

class SearchRepoimpl(private val service: MovieApiService): SearchRepository {
    override suspend fun search(q: String): Result<List<Movie>> {
        return service.search(q).map { list ->
            list.map { dTO ->
                Movie(
                    id = dTO.id.toString(),
                    title = dTO.title,
                    imageUrl = buildImageUrl(dTO.poster_path ?: "")
                )
            }
        }
    }
    private fun buildImageUrl(path: String): String {
        return if (path.isEmpty())  "" else "http://image.tmdb.org/t/p/w500$path"
    }
}