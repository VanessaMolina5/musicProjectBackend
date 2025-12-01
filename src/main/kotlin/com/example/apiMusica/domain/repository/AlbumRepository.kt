package com.example.apiMusica.domain.repository

import com.example.apiMusica.domain.model.Album

interface AlbumRepository {
    suspend fun findAll(): List<Album>
    suspend fun findById(id: String): Album?
    suspend fun create(album: Album): Album
    suspend fun update(id: String, album: Album): Album?
    suspend fun delete(id: String)
}
