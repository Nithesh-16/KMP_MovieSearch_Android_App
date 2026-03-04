package dev.Nithesh.CoreNetwork.di

import dev.Nithesh.CoreNetwork.client.HttpClientFactory
import dev.Nithesh.CoreNetwork.service.MovieApiService
import org.koin.core.module.Module
import org.koin.dsl.module

fun getCoreNetworkModule(): Module {
    return module{
        single{
            MovieApiService(HttpClientFactory.getInstance())
        }

        }

    }
