package com.example.apiMusica.infrastructure.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.ktor.server.application.*
import io.ktor.server.config.ApplicationConfig
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction

object DatabaseFactory {
    fun init(config: ApplicationConfig) {
        val driverClassName = config.property("database.driverClassName").getString()
        val jdbcURL = config.property("database.jdbcURL").getString()
        val username = config.property("database.username").getString()
        val password = config.property("database.password").getString()
        val maximumPoolSize = config.property("database.maximumPoolSize").getString().toInt()
        val isAutoCommit = config.property("database.isAutoCommit").getString().toBoolean()
        val transactionIsolation = config.property("database.transactionIsolation").getString()

        val hikariConfig = HikariConfig().apply {
            this.driverClassName = driverClassName
            this.jdbcUrl = jdbcURL
            this.username = username
            this.password = password
            this.maximumPoolSize = maximumPoolSize
            this.isAutoCommit = isAutoCommit
            this.transactionIsolation = transactionIsolation
            validate()
        }

        val dataSource = HikariDataSource(hikariConfig)
        Database.connect(dataSource)
    }


    suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction { block() }


    suspend fun dbCommand(block: suspend () -> Unit) {
        newSuspendedTransaction { block() }
    }
    

    suspend fun dbIntQuery(block: suspend () -> Int): Int =
        newSuspendedTransaction { block() }
}
