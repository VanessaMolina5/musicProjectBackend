package com.example.apiMusica.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Song(
    val id: String,
    val title: String,
    val artistId: String,
    val albumId: String,
    val duration: Int
)
