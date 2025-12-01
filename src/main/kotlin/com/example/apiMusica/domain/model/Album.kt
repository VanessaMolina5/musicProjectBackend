package com.example.apiMusica.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Album(
    val id: String,
    val title: String,
    val releaseYear: Int,
    val artistId: String,
    val createdAt: String? = null,
    val updatedAt: String? = null
)
