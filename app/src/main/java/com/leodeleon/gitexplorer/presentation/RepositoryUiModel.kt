package com.leodeleon.gitexplorer.presentation

import com.leodeleon.gitexplorer.domain.Repository

data class RepositoryUiModel(
    val id: String,
    val fullName: String,
    val owner: String,
    val name: String,
    val description: String,
    val imageUrl: String?,
    val language: String,
    val forks: String,
    val stars: String,
    val issues: String,
    val releaseTag: String
)

fun Repository.toUiModel(): RepositoryUiModel {
    return RepositoryUiModel(
        id = "${owner}/${name}",
        fullName = "${owner} / ${name}",
        owner = owner,
        name = name,
        description = description ?: "",
        imageUrl = imageUrl,
        language = details?.primaryLanguage ?: "",
        forks = details?.forkCount?.toString() ?: "0",
        stars = details?.stargazerCount?.toString() ?: "0",
        issues = details?.issueCount?.toString() ?: "0",
        releaseTag = latestRelease ?: ""
    )
}

