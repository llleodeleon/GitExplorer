package com.leodeleon.gitexplorer.data

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.network.okHttpClient
import com.leodeleon.gitexplorer.BuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object GraphqlClient {
    val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC })
        .build()

    val instance = ApolloClient.Builder()
        .serverUrl("https://api.github.com/graphql")
        .okHttpClient(okHttpClient)
        .addHttpHeader("Authorization", "Bearer ${BuildConfig.GITHUB_API_KEY}")
        .addHttpHeader("User-Agent", "Gitexplorer")
        .build()
}

