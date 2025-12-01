package com.example.apiMusica.infrastructure.driven_adapters

import com.example.apiMusica.domain.model.Artist
import com.example.apiMusica.domain.repository.ArtistRepository
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbCommand
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbIntQuery
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbQuery
import com.example.apiMusica.infrastructure.driven_adapters.persistence.ArtistTable
import org.jetbrains.exposed.sql.*
import kotlinx.datetime.Clock
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

class PostgresArtistRepository : ArtistRepository {

    private fun toArtist(row: ResultRow) = Artist(
        id = row[ArtistTable.id].value.toString(),
        name = row[ArtistTable.name],
        genre = row[ArtistTable.genre],
        createdAt = row[ArtistTable.createdAt].toString(),
        updatedAt = row[ArtistTable.updatedAt].toString()
    )

    override suspend fun findAll(): List<Artist> = dbQuery {
        ArtistTable.selectAll().map(::toArtist)
    }

    override suspend fun findById(id: String): Artist? = dbQuery {
        ArtistTable.select { ArtistTable.id eq UUID.fromString(id) }
            .map(::toArtist)
            .singleOrNull()
    }

    override suspend fun create(artist: Artist): Artist {
        val newId = UUID.randomUUID()
        dbCommand {
            ArtistTable.insert {
                it[id] = newId
                it[name] = artist.name
                it[genre] = artist.genre
                it[createdAt] = Clock.System.now()
                it[updatedAt] = Clock.System.now()
            }
        }
        return artist.copy(id = newId.toString())
    }

    override suspend fun update(id: String, artist: Artist): Artist? {
        val updatedRows = dbIntQuery {
            ArtistTable.update({ ArtistTable.id eq UUID.fromString(id) }) {
                it[name] = artist.name
                it[genre] = artist.genre
                it[updatedAt] = Clock.System.now()
            }
        }
        return if (updatedRows > 0) artist.copy(id = id) else null
    }

    override suspend fun delete(id: String) {
        dbCommand {
            ArtistTable.deleteWhere { ArtistTable.id eq UUID.fromString(id) }
        }
    }
}