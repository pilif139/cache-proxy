package com.pilif139.features.proxy

import io.ktor.server.request.path
import io.ktor.server.request.queryString
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.routing.get

fun Route.proxyHandler(){
    get("{...}") {
        val urlPath = "${call.request.path()}?${call.request.queryString()}"
        call.respondText { "Hello from proxy. Requested url $urlPath" }
    }
}