package com.pilif139.features.proxy

import com.pilif139.features.proxy.cache.CacheStrategy
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.server.request.path
import io.ktor.server.request.queryString
import io.ktor.server.routing.RoutingRequest

class ProxyService(
    private val cacheStrategy: CacheStrategy,
    private val httpClient: HttpClient
){
    fun handle(request: RoutingRequest){
        val key = "${request.path()}?${request.queryString()}"

        val cachedResponse = cacheStrategy.get(key,
            fetcher = { httpClient.get(request.path()).bodyAsText() },
            ttlSeconds = null
        )
    }
}