package dev.nithesh.details.data.di

import dev.nithesh.details.data.repository.DetailsRepoImpl
import dev.nithesh.details.domain.repository.DetailsRepository
import org.koin.core.module.Module
import org.koin.dsl.module

fun getDetailsDataModule(): Module{
    return module {
        single <DetailsRepository>{ DetailsRepoImpl(get()) }
    }
}