package com.pilif139.features.proxy

import com.pilif139.features.cli.CliArgs
import com.pilif139.features.proxy.cache.CacheAside
import com.pilif139.features.proxy.cache.CacheStrategy
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import org.koin.dsl.onClose
import kotlin.time.DurationUnit

val proxyModule = module {
    single<CacheStrategy> {
        when(get<CliArgs>().cachingStrategy){
            "cache-aside" -> CacheAside(get(), get<CliArgs>().ttlSeconds)
            else -> CacheAside(get()) // TODO: Some default option goes here, also replace the cachingStrategy from string to some enum
        }
    }
    singleOf(::ProxyService)
    single {
        HttpClient(CIO) {
            install(HttpTimeout) {
                requestTimeoutMillis = 5000
            }
        }
    } onClose {
        it?.close()
    }
}