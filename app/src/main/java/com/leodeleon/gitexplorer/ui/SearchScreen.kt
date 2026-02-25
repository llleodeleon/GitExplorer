package com.leodeleon.gitexplorer.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.leodeleon.gitexplorer.domain.Repository
import com.leodeleon.gitexplorer.presentation.SearchUiState
import com.leodeleon.gitexplorer.presentation.SearchViewModel

@Composable
fun SearchScreen(viewModel: SearchViewModel, modifier: Modifier = Modifier) {
    var query by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        TextField(
            value = query,
            onValueChange = {
                query = it
                viewModel.search(it)
            },
            label = { Text("Search Repositories") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = uiState) {
            is SearchUiState.Idle -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Enter a query to search")
                }
            }
            is SearchUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is SearchUiState.Success -> {
                RepositoryList(repositories = state.repositories)
            }
            is SearchUiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun RepositoryList(repositories: List<Repository>) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(repositories) { repository ->
            RepositoryItem(repository)
        }
    }
}

@Composable
fun RepositoryItem(repository: Repository) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = repository.imageUrl,
                contentDescription = null,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = repository.name, style = MaterialTheme.typography.titleMedium)
                Text(text = repository.owner, style = MaterialTheme.typography.bodySmall)
                repository.description?.let {
                    Text(text = it, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
                }
                repository.details?.let { details ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        details.primaryLanguage?.let {
                            Text(text = it, style = MaterialTheme.typography.labelSmall)
                        }
                        Text(text = "⭐ ${details.stargazerCount}", style = MaterialTheme.typography.labelSmall)
                        Text(text = "🍴 ${details.forkCount}", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}
