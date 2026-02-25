package com.leodeleon.gitexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leodeleon.gitexplorer.data.GraphqlClient
import com.leodeleon.gitexplorer.data.SearchDataSource
import com.leodeleon.gitexplorer.presentation.RepositoryUiModel
import com.leodeleon.gitexplorer.presentation.SearchViewModel
import com.leodeleon.gitexplorer.ui.RepositoryDetailsScreen
import com.leodeleon.gitexplorer.ui.SearchScreen
import com.leodeleon.gitexplorer.ui.theme.GitexplorerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        var keepSplashScreen = true
        splashScreen.setKeepOnScreenCondition { keepSplashScreen }
        window.decorView.postDelayed({ keepSplashScreen = false }, 3000)

        enableEdgeToEdge()
        setContent {

            GitexplorerTheme {
                GitexplorerApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun GitexplorerApp() {
    val dataSource = remember { SearchDataSource(GraphqlClient.instance) }
    val searchViewModel: SearchViewModel = viewModel(factory = SearchViewModel.provideFactory(dataSource))
    val selectedRepository = remember { mutableStateOf<RepositoryUiModel?>(null) }

    if (selectedRepository.value != null) {
        BackHandler {
            selectedRepository.value = null
        }
        RepositoryDetailsScreen(
            repository = selectedRepository.value!!,
            onBack = { selectedRepository.value = null }
        )
    } else {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            SearchScreen(
                viewModel = searchViewModel,
                onRepositoryClick = { selectedRepository.value = it },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}


