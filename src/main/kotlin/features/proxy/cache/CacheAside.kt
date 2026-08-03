package com.pilif139.features.proxy.cache

import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.util.toMap
import kotlinx.coroutines.future.await
import org.redisson.api.RedissonClient
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toJavaDuration

class CacheAside(
    private val redissonClient: RedissonClient,
    private val defaultTtl: Duration = 60.seconds
) : CacheStrategy {

    override suspend fun get(key: String, fetcher: suspend () -> HttpResponse): CachedResponse {
        val bucket = redissonClient.getBucket<CachedResponse>(key)

        bucket.get()
            ?.takeUnless { it.needsRevalidation() }
            ?.let { return it }

        val response = fetcher()
        val newCached = CachedResponse(
            body = response.bodyAsText(),
            headers = response.headers.toMap().mapKeys { it.key.lowercase() },
            statusCode = response.status.value
        )

        if (newCached.storeable()) {
            bucket.setAsync(newCached, newCached.maxAge(defaultTtl).toJavaDuration()).await()
        }

        return newCached
    }
}

private val CachedResponse.cacheControl: String?
    get() = headers["cache-control"]?.firstOrNull()

private val String.cacheControlDirectives: Set<String>
    get() = split(',')
        .mapTo(mutableSetOf()) { it.trim().substringBefore('=') }

private fun CachedResponse.needsRevalidation(): Boolean {
    val directives = cacheControl?.cacheControlDirectives ?: return false
    return "no-cache" in directives ||
        "must-revalidate" in directives ||
        "proxy-revalidate" in directives ||
        maxAge() == Duration.ZERO
}

private fun CachedResponse.storeable(): Boolean {
    val directives = cacheControl?.cacheControlDirectives ?: return true
    return "no-store" !in directives && "private" !in directives
}

private fun CachedResponse.maxAge(defaultTtl: Duration = 60.seconds): Duration =
    cacheControl?.split(',')
        ?.firstNotNullOfOrNull { directive ->
            directive.trim()
                .takeIf { it.startsWith("max-age=") }
                ?.removePrefix("max-age=")
                ?.toLongOrNull()
                ?.seconds
        }
        ?: defaultTtl
