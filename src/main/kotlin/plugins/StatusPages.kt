package com.pilif139.plugins

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respondText

fun Application.configureStatusPages(){
    install(StatusPages){
        exception<Throwable>{call, cause ->
            call.respondText(cause.message ?: "Unknown error", status = HttpStatusCode.InternalServerError)
        }
    }
}