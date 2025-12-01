package com.example.apiMusica.infrastructure.entry_points

import com.example.apiMusica.application.usecases.ArtistUseCase
import com.example.apiMusica.domain.model.Artist
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.artistRouting(artistUseCase: ArtistUseCase) {
    route("/artistas") {
        get {
            call.respond(artistUseCase.getAllArtists())
        }
        get("{id?}") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest, "Missing id")
            val artist = artistUseCase.getArtistById(id)
            if (artist != null) {
                call.respond(artist)
            } else {
                call.respond(HttpStatusCode.NotFound, "No artist with id $id")
            }
        }
        post {
            val request = call.receive<ArtistRequest>()
            val newArtist = Artist(
                id = "", 
                name = request.name,
                genre = request.genre
            )
            val createdArtist = artistUseCase.createArtist(newArtist)
            call.respond(HttpStatusCode.Created, createdArtist)
        }
        put("{id?}") {
            val id = call.parameters["id"] ?: return@put call.respond(HttpStatusCode.BadRequest, "Missing id")
            val request = call.receive<ArtistRequest>()
            val artistToUpdate = Artist(
                id = id,
                name = request.name,
                genre = request.genre
            )
            val updatedArtist = artistUseCase.updateArtist(id, artistToUpdate)
            if (updatedArtist != null) {
                call.respond(updatedArtist)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
        delete("{id?}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest, "Missing id")
            artistUseCase.deleteArtist(id)
            call.respond(HttpStatusCode.OK)
        }
    }
}
