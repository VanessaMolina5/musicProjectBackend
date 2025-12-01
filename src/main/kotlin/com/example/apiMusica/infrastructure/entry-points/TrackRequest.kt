package com.example.apiMusica.infrastructure.entry_points

import kotlinx.serialization.Serializable

@Serializable
data class TrackRequest(
    val title: String,
    val albumId: String,
    val duration: Int
)
