package com.example.apiMusica.domain.repository

import com.example.apiMusica.domain.model.Artist

interface ArtistRepository {
    suspend fun findAll(): List<Artist>
    suspend fun findById(id: String): Artist?
    suspend fun create(artist: Artist): Artist
    suspend fun update(id: String, artist: Artist): Artist?
    suspend fun delete(id: String)
}
