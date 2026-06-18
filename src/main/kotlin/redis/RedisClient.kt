package com.pilif139.redis

import org.koin.dsl.module
import org.redisson.Redisson
import org.redisson.api.RedissonClient
import org.redisson.config.Config
import org.redisson.config.TransportMode

object RedisClientFactory{
    fun createClient(url: String, password: String): RedissonClient{
        val config = Config()
        config.transportMode = TransportMode.NIO
        config.useSingleServer().address = url
        config.setPassword(password)
        return Redisson.create(config)
    }
}

val redisModule = module {
    single { RedisClientFactory.createClient(
        url = getProperty("REDIS_URL"),
        password = getProperty("REDIS_PASSWORD")
    ) }
}