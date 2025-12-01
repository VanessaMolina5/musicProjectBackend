package com.example.apiMusica.infrastructure.entry_points

import kotlinx.serialization.Serializable

@Serializable
data class AlbumRequest(
    val title: String,
    val artistId: String,
    val releaseYear: Int
)
