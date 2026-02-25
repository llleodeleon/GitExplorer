package com.leodeleon.gitexplorer.domain

import com.leodeleon.fragment.RepositoryDetailsFragment
import com.leodeleon.fragment.RepositoryFragment

data class Repository(
    val name: String,
    val owner: String,
    val description: String?,
    val imageUrl: String?,
    val details: Details?,
    val latestRelease: String?
)

data class Details(
    val primaryLanguage: String?,
    val forkCount: Int,
    val stargazerCount: Int,
    val issueCount: Int
)

fun RepositoryFragment.toDomain(): Repository {
    return Repository(
        name = name,
        owner = owner.login,
        description = description,
        imageUrl = openGraphImageUrl.toString(),
        details = repositoryDetailsFragment.toDomain(),
        latestRelease = repositoryDetailsFragment.latestRelease?.tagName
    )
}


fun RepositoryDetailsFragment.toDomain(): Details {
    return Details(
        primaryLanguage = primaryLanguage?.name,
        forkCount = forkCount,
        stargazerCount = stargazerCount,
        issueCount = issues.totalCount
    )
}