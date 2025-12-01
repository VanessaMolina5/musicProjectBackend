package com.example.apiMusica.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Artist(
    val id: String,
    val name: String,
    val genre: String,
    val createdAt: String? = null,
    val updatedAt: String? = null
)
