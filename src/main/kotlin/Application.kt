package com.example.apiMusica

import com.example.configureRouting
import com.example.configureSecurity
import com.example.configureSerialization
import com.example.apiMusica.infrastructure.config.DatabaseFactory
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    DatabaseFactory.init(environment.config)
    configureSerialization()
    configureSecurity()
    configureRouting()
}
