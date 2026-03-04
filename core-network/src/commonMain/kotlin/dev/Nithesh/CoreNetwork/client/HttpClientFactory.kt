package dev.Nithesh.CoreNetwork.client

import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {

    fun getInstance(): HttpClient{
        return HttpClient {
             install(ContentNegotiation) {
                 json(json = Json { ignoreUnknownKeys = true })
             }

            install(HttpTimeout) {
                requestTimeoutMillis = 3000
                connectTimeoutMillis = 3000
                socketTimeoutMillis = 3000
            }
            //https://api.themoviedb.org/3/search/movie
            //Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJmZDY3YTA0NjZlZWM2NjFhNThmNjQzMmQzMTE4ZDM1YiIsIm5iZiI6MTc3MDIwMDIwNS4xMzY5OTk4LCJzdWIiOiI2OTgzMWM4ZGQzNzgwNDdjM2FlNzQ5NmEiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.pgMDlNmZQtw4hrBPxrgJaGEl8VqbKxM0ISksRTju-uw
            install(DefaultRequest){
                url{
                    protocol = URLProtocol.HTTP
                    host = "api.themoviedb.org"

                }
                header(HttpHeaders.Authorization,"Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJmZDY3YTA0NjZlZWM2NjFhNThmNjQzMmQzMTE4ZDM1YiIsIm5iZiI6MTc3MDIwMDIwNS4xMzY5OTk4LCJzdWIiOiI2OTgzMWM4ZGQzNzgwNDdjM2FlNzQ5NmEiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.pgMDlNmZQtw4hrBPxrgJaGEl8VqbKxM0ISksRTju-uw")
        }

        }
    }
}