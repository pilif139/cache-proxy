package com.pilif139.infrastructure.redis

import org.koin.dsl.module
import org.redisson.api.RedissonClient

val redisModule = module {
    single<RedissonClient> { RedisClientFactory.createClient(
        url = getProperty("REDIS_URL"),
        password = getProperty("REDIS_PASSWORD")
    ) }
}