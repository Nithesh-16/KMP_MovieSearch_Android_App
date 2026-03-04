package dev.nithesh.details.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.SubcomposeAsyncImage
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DetailsScreen(modifier: Modifier = Modifier,
                  id: String,
                  onBack:()-> Unit) {    //backkkk
    val viewModel = koinViewModel<DetailsViewModel>()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(id) {
        viewModel.getMovies(id)
    }
        DetailsScreenContent(
        modifier = modifier,
        uiState = uiState,
            onBack = onBack          ///backkkkkk
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreenContent(modifier: Modifier = Modifier,
                         uiState: DetailsUiState,
                         onBack: () -> Unit) {

    Scaffold(
        topBar = {
            TopAppBar(
            title = { Text("Details") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        )
    }
    ) { innerPadding ->

        when {
            uiState.isLoading -> {
                Box(modifier = modifier.padding(innerPadding)
                    .fillMaxSize(),
                    contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()

                }
            }
            uiState.error?.isNotEmpty() == true  ->{
                Box(
                    modifier = Modifier
                        .padding(paddingValues = innerPadding)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = uiState.error?: "")
                }
            }
            uiState.movieDetails != null -> {
                val movieDetails = uiState.movieDetails

                Column(modifier = Modifier.padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())){

                    SubcomposeAsyncImage(
                        modifier = Modifier.fillMaxWidth()
                            .height(height = 600.dp),
                        model = movieDetails.imageUrl,
                        loading = {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(height = 600.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()

                            }
                        }, error = {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(height = 600.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("No image Available")

                            }

                        }, contentDescription = null,
                        contentScale = ContentScale.Crop,

                    )
                    Spacer(modifier.height(height = 16.dp))

                    Text(text = movieDetails.title, style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .fillMaxWidth(),
                    textAlign = TextAlign.Start )

                    Spacer(Modifier.height(height = 12.dp))

                    Text(text = movieDetails.overview,modifier= Modifier
                        .padding(horizontal = 12.dp)
                        .fillMaxWidth(),
                        textAlign = TextAlign.Start)

                    Spacer(Modifier.height(height = 64.dp))

                }
            }
        }
    }
}
