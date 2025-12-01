package com.example.apiMusica.application.usecases

import com.example.apiMusica.domain.model.Album
import com.example.apiMusica.domain.repository.AlbumRepository

class AlbumUseCase(private val albumRepository: AlbumRepository) {

    suspend fun createAlbum(album: Album): Album {
        return albumRepository.create(album)
    }

    suspend fun getAllAlbums(): List<Album> {
        return albumRepository.findAll()
    }

    suspend fun getAlbumById(id: String): Album? {
        return albumRepository.findById(id)
    }

    suspend fun updateAlbum(id: String, album: Album): Album? {
        return albumRepository.update(id, album)
    }

    suspend fun deleteAlbum(id: String) {
        albumRepository.delete(id)
    }
}
