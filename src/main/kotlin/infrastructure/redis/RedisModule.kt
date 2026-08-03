package com.pilif139.infrastructure.redis

import org.koin.dsl.module
import org.koin.dsl.onClose
import org.redisson.api.RedissonClient

val redisModule = module {
    single<RedissonClient> {
        val url = getProperty<String>("REDIS_URL")
        val password = getProperty<String>("REDIS_PASSWORD")

        println("Url: $url")
        println("Password: $password")

        RedisClientFactory.createClient(
        url = url,
        password = password
    ) } onClose {
        it?.shutdown()
    }
}