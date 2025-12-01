package com.example.apiMusica.infrastructure.driven_adapters

import com.example.apiMusica.domain.model.Album
import com.example.apiMusica.domain.repository.AlbumRepository
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbCommand
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbIntQuery
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbQuery
import com.example.apiMusica.infrastructure.driven_adapters.persistence.AlbumTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import kotlinx.datetime.Clock
import java.util.UUID

class PostgresAlbumRepository : AlbumRepository {

    private fun toAlbum(row: ResultRow) = Album(
        id = row[AlbumTable.id].value.toString(),
        title = row[AlbumTable.title],
        releaseYear = row[AlbumTable.releaseYear],
        artistId = row[AlbumTable.artistId].toString(),
        createdAt = row[AlbumTable.createdAt].toString(),
        updatedAt = row[AlbumTable.updatedAt].toString()
    )

    override suspend fun findAll(): List<Album> = dbQuery {
        AlbumTable.selectAll().map(::toAlbum)
    }

    override suspend fun findById(id: String): Album? = dbQuery {
        AlbumTable.select { AlbumTable.id eq UUID.fromString(id) }
            .map(::toAlbum)
            .singleOrNull()
    }

    override suspend fun create(album: Album): Album {
        val newId = UUID.randomUUID()
        dbCommand {
            AlbumTable.insert {
                it[id] = newId
                it[title] = album.title
                it[releaseYear] = album.releaseYear
                it[artistId] = UUID.fromString(album.artistId)
                it[createdAt] = Clock.System.now()
                it[updatedAt] = Clock.System.now()
            }
        }
        return album.copy(id = newId.toString())
    }

    override suspend fun update(id: String, album: Album): Album? {
        val updatedRows = dbIntQuery {
            AlbumTable.update({ AlbumTable.id eq UUID.fromString(id) }) {
                it[title] = album.title
                it[releaseYear] = album.releaseYear
                it[artistId] = UUID.fromString(album.artistId)
                it[updatedAt] = Clock.System.now()
            }
        }
        return if (updatedRows > 0) album.copy(id = id) else null
    }

    override suspend fun delete(id: String) {
        dbCommand {
            AlbumTable.deleteWhere { AlbumTable.id eq UUID.fromString(id) }
        }
    }
}