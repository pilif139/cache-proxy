package com.pilif139

import com.pilif139.features.cli.CliArgs
import com.pilif139.plugins.configureKoin
import com.pilif139.plugins.configureMonitoring
import com.pilif139.plugins.configureRouting
import com.pilif139.plugins.configureStatusPages
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.github.cdimascio.dotenv.dotenv

fun main(args: Array<String>) {
    dotenv{
        systemProperties = true
    }

    val cliArgs = CliArgs.parse(args)

    embeddedServer(Netty, port = cliArgs.port){
        configureKoin(cliArgs)
        configureMonitoring()
        configureStatusPages()
        configureRouting()
    }.start(wait = true)
}
