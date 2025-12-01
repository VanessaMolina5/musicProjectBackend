package com.example

import com.example.apiMusica.application.usecases.AlbumUseCase
import com.example.apiMusica.application.usecases.ArtistUseCase
import com.example.apiMusica.application.usecases.TrackUseCase
import com.example.apiMusica.infrastructure.driven_adapters.PostgresAlbumRepository
import com.example.apiMusica.infrastructure.driven_adapters.PostgresArtistRepository
import com.example.apiMusica.infrastructure.driven_adapters.PostgresTrackRepository
import com.example.apiMusica.infrastructure.entry_points.albumRouting
import com.example.apiMusica.infrastructure.entry_points.artistRouting
import com.example.apiMusica.infrastructure.entry_points.trackRouting
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {

    val artistRepository = PostgresArtistRepository()
    val albumRepository = PostgresAlbumRepository()
    val trackRepository = PostgresTrackRepository()

    val artistUseCase = ArtistUseCase(artistRepository)
    val albumUseCase = AlbumUseCase(albumRepository)
    val trackUseCase = TrackUseCase(trackRepository)

    routing {
        // Group all routes under /api
        route("/api") {
            get("/") {
                call.respondText("API is running!")
            }

            artistRouting(artistUseCase)
            albumRouting(albumUseCase)
            trackRouting(trackUseCase)
        }
    }
}
