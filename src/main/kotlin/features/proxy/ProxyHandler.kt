package com.pilif139.features.proxy

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import org.koin.ktor.ext.inject

fun Route.proxyHandler(){
    val proxyService: ProxyService by inject()

    get("{...}") {
        val result = proxyService.handle(call.request)

        for (header in result.headers){
            header.value.forEach {
                call.response.header(header.key, it)
            }
        }
        
        call.response.status(HttpStatusCode.fromValue(result.statusCode))
        call.application.environment.log.debug("{}", result)
        call.respond(result.body)
    }
}