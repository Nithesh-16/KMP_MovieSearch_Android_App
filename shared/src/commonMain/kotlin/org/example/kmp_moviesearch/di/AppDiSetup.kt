package org.example.kmp_moviesearch.di

import dev.Nithesh.CoreNetwork.di.getCoreNetworkModule
import dev.nithesh.details.data.di.getDetailsDataModule
import dev.nithesh.details.domain.di.getDetailsDomainModule
import dev.nithesh.details.ui.di.getDetailsUiModule
import dev.nithesh.search.data.di.getSearchDataModule
import dev.nithesh.search.di.getSearchUiModule
import dev.nithesh.search.domain.di.getDomainSearchModule
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun initKoin(){
    startKoin {
        modules (
            getCoreNetworkModule(),
            getSearchDataModule(),
           getDomainSearchModule(),
            getSearchUiModule(),

            getDetailsUiModule(),
            getDetailsDomainModule(),
            getDetailsDataModule()
        )
    }
}