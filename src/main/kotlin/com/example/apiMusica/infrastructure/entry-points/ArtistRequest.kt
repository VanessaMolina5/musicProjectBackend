package com.example.apiMusica.infrastructure.entry_points

import kotlinx.serialization.Serializable

@Serializable
data class ArtistRequest(
    val name: String,
    val genre: String
)
