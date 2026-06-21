package com.pilif139.features.proxy

import io.ktor.server.request.path
import io.ktor.server.request.queryString
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import org.koin.ktor.ext.inject

fun Route.proxyHandler(){
    val proxyService: ProxyService by inject()

    get("{...}") {
        val result = proxyService.handle(call.request)

    }
}