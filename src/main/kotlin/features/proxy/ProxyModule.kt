package com.pilif139.features.proxy

import com.pilif139.features.cli.CliArgs
import com.pilif139.features.proxy.cache.CacheStrategy
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single

data class ProxyConfig(
    val targetUrl: String,
    val strategy: CacheStrategy,
    val ttlSeconds: Long = 60 * 60
)

val proxyModule = module {
    single { ProxyConfig(get<CliArgs>().url, get(), get()) }
    single<ProxyService>()
    single {
        HttpClient(CIO) {
            install(HttpTimeout) {
                requestTimeoutMillis = 5000
            }
        }
    }
}