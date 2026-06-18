package com.pilif139.proxy

import com.pilif139.redis.redisModule
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.request.path
import io.ktor.server.request.queryString
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.path
import io.ktor.server.routing.query
import io.ktor.server.routing.routing
import org.koin.environmentProperties
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureProxy(){
    install(Koin){
        slf4jLogger()

        environmentProperties()

        allowOverride(false)

        modules(redisModule)
    }

    routing {
        get("{...}") {
            val urlPath = "${call.request.path()}?${call.request.queryString()}"
            call.respondText { "Hello from proxy. Requested url $urlPath" }
        }
    }
}