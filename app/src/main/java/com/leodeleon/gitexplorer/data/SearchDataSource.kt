package com.leodeleon.gitexplorer.data

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import com.apollographql.apollo.ApolloClient
import com.leodeleon.RepositorySearchQuery
import com.leodeleon.gitexplorer.domain.Repository
import com.leodeleon.gitexplorer.domain.toDomain

class SearchDataSource(private val client: ApolloClient) {

    suspend fun search(query: String): Either<DataError, List<Repository>> {
        val response = client.query(RepositorySearchQuery(query)).execute()
        return either {
            val data = response.data
            val search = data?.search
            ensure(search != null) {
                val errorMsg = response.exception?.message 
                    ?: response.errors?.firstOrNull()?.message 
                    ?: "No data"
                DataError.Apollo(errorMsg)
            }
            val nodes = search.repositorySearchResult.nodes ?: emptyList()
            nodes.mapNotNull { it?.repositoryFragment?.toDomain() }
        }
    }

}