package com.pilif139.features.cli

class InvalidPortArgumentException(port: String) : IllegalArgumentException("Invalid port number: $port")
class InvalidUrlArgumentException(url: String, message: String?) :
    IllegalArgumentException("Invalid URL: $url${message?.let { " - $it" } ?: ""}")
class InvalidCachingStrategyArgumentException(strategy: String) : IllegalArgumentException("Invalid caching strategy: $strategy")

data class CliArgs(
    val port: Int = 8080,
    val url: String,
    val cachingStrategy: String
) {

    companion object {
        fun parse(args: Array<String>): CliArgs {
            var port = 8080
            var url: String? = null
            var cachingStrategy: String? = null

            for (argument in args) {
                when {
                    argument.startsWith("--port=") -> {
                        val portArgument = argument.substringAfter("--port=")
                        port = portArgument.toIntOrNull()
                            ?: throw InvalidPortArgumentException(portArgument)
                        if (port !in 1..65535) {
                            throw InvalidPortArgumentException(portArgument)
                            }
                    }

                    argument.startsWith("--url=") -> {
                        url = argument.substringAfter("--url=")
                        if (url.isBlank()) {
                            throw InvalidUrlArgumentException(url, "URL cannot be blank")
                        }
                        if (!url.startsWith("http://") && !url.startsWith("https://")) {
                            throw InvalidUrlArgumentException(url, "URL must start with http:// or https://")
                        }
                        // don't validate domain name since we can cache URLs like http://localhost or http://127.0.0.1
                    }

                    argument.startsWith("--strategy=") -> {
                        cachingStrategy = argument.substringAfter("--strategy=")
                        if (cachingStrategy.isBlank()) {
                            throw InvalidCachingStrategyArgumentException(cachingStrategy)
                        }
                    }

                    argument.startsWith("--") -> {
                        throw IllegalArgumentException("Unknown argument: $argument")
                    }

                    else -> throw IllegalArgumentException("Unknown argument: $argument")
                }
            }

            if (url.isNullOrBlank() || cachingStrategy.isNullOrBlank()) {
                throw IllegalArgumentException("Missing required arguments: url or caching strategy")
            }

            return CliArgs(
                port = port,
                url = url,
                cachingStrategy = cachingStrategy
            )
        }
    }
}
