package com.pilif139.features.proxy.cache

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.util.toMap
import org.redisson.api.RedissonClient
import java.util.Locale.getDefault
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toJavaDuration

class CacheAside(
    private val redissonClient: RedissonClient
) : CacheStrategy {

    override suspend fun get(
        key: String,
        fetcher: suspend () -> HttpResponse,
        ttlSeconds: Long
    ): CachedResponse {
        val cachedBucket = redissonClient.getBucket<CachedResponse>(key)
        val cachedValue = cachedBucket.get()

        if( cachedValue != null ){
            return cachedValue
        }

        val response = fetcher()

        val newCached = CachedResponse(
            body = response.bodyAsText(),
            headers = response.headers.toMap().mapKeys { it.key.lowercase(getDefault()) },
            statusCode = response.status.value
        )

        cachedBucket.setAsync(newCached, ttlSeconds.seconds.toJavaDuration())

        return newCached
    }
}