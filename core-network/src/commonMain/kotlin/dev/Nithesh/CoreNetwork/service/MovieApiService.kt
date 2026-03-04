package dev.Nithesh.CoreNetwork.service

import dev.Nithesh.CoreNetwork.model.MovieDTO
import dev.Nithesh.CoreNetwork.model.MovieDetailsResponse
import dev.Nithesh.CoreNetwork.model.SearchResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class MovieApiService(private val client: HttpClient) {

    suspend fun search(q: String): Result<List<MovieDTO>>{
       return  try {
            val searchResponse = client.get("3/search/movie"){
                 parameter("query",q)

             }.body<SearchResponse>()

             Result.success(searchResponse.results)

         }catch (e:Exception){
             Result.failure(e)
         }
    }
    //https://api.themoviedb.org/3/movie/{movie_id}
    //@Suppress("SuspiciousIndentation")
    suspend fun getMovieDetails(id: String): Result<MovieDetailsResponse>{
        return try {
          val movieDetailResponse =  client.get("3/movie/${id}").body<MovieDetailsResponse>()
            Result.success(movieDetailResponse)

        }catch (e:Exception){
            Result.failure(e)

        }
    }


    }

