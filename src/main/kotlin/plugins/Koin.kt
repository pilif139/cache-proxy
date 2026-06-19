package com.pilif139.plugins

import com.pilif139.infrastructure.redis.redisModule
import io.ktor.server.application.Application
import io.ktor.server.application.install
import org.koin.environmentProperties
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()

        environmentProperties()

        allowOverride(false)

        modules(redisModule)
    }
}