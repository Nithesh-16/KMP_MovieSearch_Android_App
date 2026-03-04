package dev.nithesh.search.data.di

import dev.nithesh.search.data.repository.SearchRepoimpl
import dev.nithesh.search.domain.repository.SearchRepository
import org.koin.core.module.Module
import org.koin.dsl.module

fun getSearchDataModule(): Module{
    return module {
        single<SearchRepository> { SearchRepoimpl(get())
        }

    }

}