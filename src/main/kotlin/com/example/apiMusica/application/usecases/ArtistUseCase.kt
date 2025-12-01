package com.example.apiMusica.application.usecases

import com.example.apiMusica.domain.model.Artist
import com.example.apiMusica.domain.repository.ArtistRepository

class ArtistUseCase(private val artistRepository: ArtistRepository) {

    suspend fun createArtist(artist: Artist): Artist {
        return artistRepository.create(artist)
    }

    suspend fun getAllArtists(): List<Artist> {
        return artistRepository.findAll()
    }

    suspend fun getArtistById(id: String): Artist? {
        return artistRepository.findById(id)
    }

    suspend fun updateArtist(id: String, artist: Artist): Artist? {
        return artistRepository.update(id, artist)
    }

    suspend fun deleteArtist(id: String) {
        artistRepository.delete(id)
    }
}
