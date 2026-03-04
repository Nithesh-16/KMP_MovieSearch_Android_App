package dev.nithesh.details.domain.useCases

import dev.nithesh.details.domain.repository.DetailsRepository

class GetMovieDetailsUseCase(private val detailsRepository: DetailsRepository)  {
    suspend fun execute(id: String) = detailsRepository.getMovieDetails(id)




}


