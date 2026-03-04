package dev.nithesh.search.domain.di

import dev.nithesh.search.domain.useCases.SearchUseCase
import org.koin.core.module.Module
import org.koin.dsl.module

fun getDomainSearchModule(): Module {
    return module {
        factory{
            SearchUseCase(get())

        }
    }

}