package com.pilif139.features.proxy.cache

interface CacheStrategy {
    fun get(key: String, fetcher: suspend () -> String, ttlSeconds: Long?): String
}