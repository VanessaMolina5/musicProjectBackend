package com.example.apiMusica.infrastructure.driven_adapters

import com.example.apiMusica.domain.model.Track
import com.example.apiMusica.domain.repository.TrackRepository
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbCommand
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbIntQuery
import com.example.apiMusica.infrastructure.config.DatabaseFactory.dbQuery
import com.example.apiMusica.infrastructure.driven_adapters.persistence.TrackTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import kotlinx.datetime.Clock
import java.util.UUID

class PostgresTrackRepository : TrackRepository {

    private fun toTrack(row: ResultRow) = Track(
        id = row[TrackTable.id].value.toString(),
        title = row[TrackTable.title],
        duration = row[TrackTable.duration],
        albumId = row[TrackTable.albumId].toString(),
        createdAt = row[TrackTable.createdAt].toString(),
        updatedAt = row[TrackTable.updatedAt].toString()
    )

    override suspend fun findAll(): List<Track> = dbQuery {
        TrackTable.selectAll().map(::toTrack)
    }

    override suspend fun findById(id: String): Track? = dbQuery {
        TrackTable.select { TrackTable.id eq UUID.fromString(id) }
            .map(::toTrack)
            .singleOrNull()
    }

    override suspend fun create(track: Track): Track {
        val newId = UUID.randomUUID()
        dbCommand {
            TrackTable.insert {
                it[id] = newId
                it[title] = track.title
                it[duration] = track.duration
                it[albumId] = UUID.fromString(track.albumId)
                it[createdAt] = Clock.System.now()
                it[updatedAt] = Clock.System.now()
            }
        }
        return track.copy(id = newId.toString())
    }

    override suspend fun update(id: String, track: Track): Track? {
        val updatedRows = dbIntQuery {
            TrackTable.update({ TrackTable.id eq UUID.fromString(id) }) {
                it[title] = track.title
                it[duration] = track.duration
                it[albumId] = UUID.fromString(track.albumId)
                it[updatedAt] = Clock.System.now()
            }
        }
        return if (updatedRows > 0) track.copy(id = id) else null
    }

    override suspend fun delete(id: String) {
        dbCommand {
            TrackTable.deleteWhere { TrackTable.id eq UUID.fromString(id) }
        }
    }
}