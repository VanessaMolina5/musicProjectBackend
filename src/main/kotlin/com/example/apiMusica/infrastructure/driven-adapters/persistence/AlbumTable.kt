package com.example.apiMusica.infrastructure.driven_adapters.persistence

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.timestamp

object AlbumTable : UUIDTable("albumes") {
    val title = varchar("title", 150)
    val releaseYear = integer("release_year")
    val artistId = uuid("artist_id").references(ArtistTable.id)
    val createdAt = timestamp("created_at")
    val updatedAt = timestamp("updated_at")
}
