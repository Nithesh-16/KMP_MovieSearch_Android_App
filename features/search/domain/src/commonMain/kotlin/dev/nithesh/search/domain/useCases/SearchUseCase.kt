package dev.nithesh.search.domain.useCases

import dev.nithesh.search.domain.repository.SearchRepository

class SearchUseCase(private val searchRepository: SearchRepository) {

    suspend fun execute(q: String) = searchRepository.search(q)


}