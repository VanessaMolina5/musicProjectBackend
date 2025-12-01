package com.example.apiMusica.infrastructure.driven_adapters

import com.example.apiMusica.domain.model.Album
import com.example.apiMusica.domain.repository.AlbumRepository
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class InMemoryAlbumRepository : AlbumRepository {

    private val albums = ConcurrentHashMap<String, Album>()

    override suspend fun findAll(): List<Album> {
        return albums.values.toList()
    }

    override suspend fun findById(id: String): Album? {
        return albums[id]
    }

    override suspend fun create(album: Album): Album {
        val newId = UUID.randomUUID().toString()
        val newAlbum = album.copy(id = newId)
        albums[newId] = newAlbum
        return newAlbum
    }

    override suspend fun update(id: String, album: Album): Album? {
        return if (albums.containsKey(id)) {
            val updatedAlbum = album.copy(id = id)
            albums[id] = updatedAlbum
            updatedAlbum
        } else {
            null
        }
    }

    override suspend fun delete(id: String) {
        albums.remove(id)
    }
}
