package com.example.apiMusica.application.usecases

import com.example.apiMusica.domain.model.Track
import com.example.apiMusica.domain.repository.TrackRepository

class TrackUseCase(private val trackRepository: TrackRepository) {

    suspend fun createTrack(track: Track): Track {
        return trackRepository.create(track)
    }

    suspend fun getAllTracks(): List<Track> {
        return trackRepository.findAll()
    }

    suspend fun getTrackById(id: String): Track? {
        return trackRepository.findById(id)
    }

    suspend fun updateTrack(id: String, track: Track): Track? {
        return trackRepository.update(id, track)
    }

    suspend fun deleteTrack(id: String) {
        trackRepository.delete(id)
    }
}
