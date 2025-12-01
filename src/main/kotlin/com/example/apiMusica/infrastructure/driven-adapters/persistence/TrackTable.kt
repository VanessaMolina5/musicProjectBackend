package com.example.apiMusica.infrastructure.driven_adapters.persistence

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.timestamp
object TrackTable : UUIDTable("tracks") {
    val title = varchar("title", 150)
    val duration = integer("duration")
    val albumId = uuid("album_id").references(AlbumTable.id) // Changed this line
    val createdAt = timestamp("created_at")
    val updatedAt = timestamp("updated_at")
}
