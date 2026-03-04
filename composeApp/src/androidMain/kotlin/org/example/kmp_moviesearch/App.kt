package org.example.kmp_moviesearch

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import dev.nithesh.details.ui.DetailsScreen
import org.jetbrains.compose.resources.painterResource

import kmp_moviesearch.composeapp.generated.resources.Res
import kmp_moviesearch.composeapp.generated.resources.compose_multiplatform
import org.example.kmp_moviesearch.Navigation.BaseNavGraph
import org.example.kmp_moviesearch.Navigation.DetailsNavGraph
import org.example.kmp_moviesearch.Navigation.SearchNavGraph

@Composable
@Preview
fun App() {
    MaterialTheme {

        Scaffold (
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)

                .fillMaxSize(),
        ) {innerPadding->
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = SearchNavGraph.Dest.Root) {
                listOf<BaseNavGraph>(
                    SearchNavGraph,
                    DetailsNavGraph

                ).forEach {
                    it.build(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        navController = navController,
                        navGraphBuilder = this
                    )
                }
            }

            }
        }
}