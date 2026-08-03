package com.pilif139.features.proxy.cache

data class CachedResponse(
    val body: String,
    val headers: Map<String, List<String>>,
    val statusCode: Int
)
