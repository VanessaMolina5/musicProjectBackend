package com.example.apiMusica.infrastructure.driven_adapters.persistence

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.timestamp

object ArtistTable : UUIDTable("artistas") {
    val name = varchar("name", 100)
    val genre = varchar("genre", 50)
    val createdAt = timestamp("created_at")
    val updatedAt = timestamp("updated_at")
}

