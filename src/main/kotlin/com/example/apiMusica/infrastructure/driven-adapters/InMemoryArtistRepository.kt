package com.example.apiMusica.infrastructure.driven_adapters

import com.example.apiMusica.domain.model.Artist
import com.example.apiMusica.domain.repository.ArtistRepository
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class InMemoryArtistRepository : ArtistRepository {

    private val artists = ConcurrentHashMap<String, Artist>()

    override suspend fun findAll(): List<Artist> {
        return artists.values.toList()
    }

    override suspend fun findById(id: String): Artist? {
        return artists[id]
    }

    override suspend fun create(artist: Artist): Artist {
        val newId = UUID.randomUUID().toString()
        val newArtist = artist.copy(id = newId)
        artists[newId] = newArtist
        return newArtist
    }

    override suspend fun update(id: String, artist: Artist): Artist? {
        return if (artists.containsKey(id)) {
            val updatedArtist = artist.copy(id = id)
            artists[id] = updatedArtist
            updatedArtist
        } else {
            null
        }
    }

    override suspend fun delete(id: String) {
        artists.remove(id)
    }
}
