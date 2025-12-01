package com.example.apiMusica.domain.repository

import com.example.apiMusica.domain.model.Track

interface TrackRepository {
    suspend fun findAll(): List<Track>
    suspend fun findById(id: String): Track?
    suspend fun create(track: Track): Track
    suspend fun update(id: String, track: Track): Track?
    suspend fun delete(id: String)
}
