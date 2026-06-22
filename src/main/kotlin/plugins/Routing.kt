package com.pilif139.plugins

import com.pilif139.features.proxy.proxyHandler
import io.ktor.server.application.Application
import io.ktor.server.routing.routing

fun Application.configureRouting(){
    routing {
        proxyHandler()
    }
}