package com.pilif139

import com.pilif139.features.cli.CliArgs
import io.github.cdimascio.dotenv.dotenv

fun main(args: Array<String>) {
    dotenv{
        systemProperties = true
    }

    val cliArgs = CliArgs.parse(args)

    System.setProperty("CACHE_PROXY_URL", cliArgs.url)
    System.setProperty("CACHE_PROXY_STRATEGY", cliArgs.cachingStrategy)

    io.ktor.server.netty.EngineMain.main(arrayOf("-port=${cliArgs.port}"))
}
