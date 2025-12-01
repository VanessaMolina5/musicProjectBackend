package com.example.apiMusica.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Track(
    val id: String,
    val title: String,
    val duration: Int,
    val albumId: String,
    val createdAt: String? = null,
    val updatedAt: String? = null
)
