package com.leodeleon.gitexplorer.data

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.network.okHttpClient
import com.leodeleon.gitexplorer.BuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

object GraphqlClient {
    val loggingInterceptor =
        HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }

    val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(loggingInterceptor)
        .build()

    val instance = ApolloClient.Builder()
        .serverUrl("https://api.github.com/graphql")
        .okHttpClient(okHttpClient)
        .addHttpHeader("Authorization", "Bearer ${BuildConfig.GITHUB_API_KEY}")
        .addHttpHeader("User-Agent", "Gitexplorer")
        .build()
}

