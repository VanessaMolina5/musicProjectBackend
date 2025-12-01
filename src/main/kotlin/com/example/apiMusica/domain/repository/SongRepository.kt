package com.example.apiMusica.domain.repository

import com.example.apiMusica.domain.model.Song

interface SongRepository {
    fun findAll(): List<Song>
    fun findById(id: String): Song?
    fun save(song: Song): Song
    fun delete(id: String)
}
