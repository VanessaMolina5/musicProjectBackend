package com.example.apiMusica.infrastructure.driven_adapters

import com.example.apiMusica.domain.model.Track
import com.example.apiMusica.domain.repository.TrackRepository
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class InMemoryTrackRepository : TrackRepository {

    private val tracks = ConcurrentHashMap<String, Track>()

    override suspend fun findAll(): List<Track> {
        return tracks.values.toList()
    }

    override suspend fun findById(id: String): Track? {
        return tracks[id]
    }

    override suspend fun create(track: Track): Track {
        val newId = UUID.randomUUID().toString()
        val newTrack = track.copy(id = newId)
        tracks[newId] = newTrack
        return newTrack
    }

    override suspend fun update(id: String, track: Track): Track? {
        return if (tracks.containsKey(id)) {
            val updatedTrack = track.copy(id = id)
            tracks[id] = updatedTrack
            updatedTrack
        } else {
            null
        }
    }

    override suspend fun delete(id: String) {
        tracks.remove(id)
    }
}
