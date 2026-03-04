package dev.nithesh.details.domain.di

import dev.nithesh.details.domain.useCases.GetMovieDetailsUseCase
import org.koin.core.module.Module
import org.koin.dsl.module

fun getDetailsDomainModule(): Module {
    return module{
        factory{ GetMovieDetailsUseCase(get()) }

    }

}