package com.pilif139.features.proxy

import com.pilif139.features.cli.CliArgs
import com.pilif139.features.proxy.cache.CacheStrategy
import com.pilif139.features.proxy.cache.CachedResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.server.request.path
import io.ktor.server.request.queryString
import io.ktor.server.routing.RoutingRequest

class ProxyService(
    private val cacheStrategy: CacheStrategy,
    private val httpClient: HttpClient,
    private val cliArgs: CliArgs
){
    suspend fun handle(request: RoutingRequest) : CachedResponse{
        val key = "${request.path()}?${request.queryString()}"

        val cachedResponse = cacheStrategy.get(key,
            fetcher = { httpClient.get(cliArgs.url.trimEnd('/') + request.path()) },
        )

        return cachedResponse
    }
}