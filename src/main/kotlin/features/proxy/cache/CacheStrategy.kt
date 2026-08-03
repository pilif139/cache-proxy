package com.pilif139.features.proxy.cache

import io.ktor.client.statement.HttpResponse

interface CacheStrategy {
    suspend fun get(key: String, fetcher: suspend () -> HttpResponse, ttlSeconds: Long): CachedResponse
}