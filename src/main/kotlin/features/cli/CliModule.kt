package com.pilif139.features.cli

import org.koin.dsl.module

fun getCliModule(cliArgs: CliArgs) = module {
    single<CliArgs>{ cliArgs }
}