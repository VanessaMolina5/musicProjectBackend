package com.example.apiMusica.infrastructure.entry_points

import com.example.apiMusica.application.usecases.AlbumUseCase
import com.example.apiMusica.domain.model.Album
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.UUID

fun Route.albumRouting(albumUseCase: AlbumUseCase) {
    route("/albumes") {
        get {
            call.respond(albumUseCase.getAllAlbums())
        }
        get("{id?}") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest, "Missing id")
            val album = albumUseCase.getAlbumById(id)
            if (album != null) {
                call.respond(album)
            } else {
                call.respond(HttpStatusCode.NotFound, "No album with id $id")
            }
        }
        post {
            val request = call.receive<AlbumRequest>()
            try {
                UUID.fromString(request.artistId)
            } catch (e: IllegalArgumentException) {
                return@post call.respond(HttpStatusCode.BadRequest, "Invalid artistId format. Must be a valid UUID.")
            }

            val newAlbum = Album(
                id = "", 
                title = request.title,
                artistId = request.artistId,
                releaseYear = request.releaseYear
            )
            val createdAlbum = albumUseCase.createAlbum(newAlbum)
            call.respond(HttpStatusCode.Created, createdAlbum)
        }
        put("{id?}") {
            val id = call.parameters["id"] ?: return@put call.respond(HttpStatusCode.BadRequest, "Missing id")
            val request = call.receive<AlbumRequest>()
            try {
                UUID.fromString(request.artistId)
            } catch (e: IllegalArgumentException) {
                return@put call.respond(HttpStatusCode.BadRequest, "Invalid artistId format. Must be a valid UUID.")
            }
            
            val albumToUpdate = Album(
                id = id,
                title = request.title,
                artistId = request.artistId,
                releaseYear = request.releaseYear
            )
            val updatedAlbum = albumUseCase.updateAlbum(id, albumToUpdate)
            if (updatedAlbum != null) {
                call.respond(updatedAlbum)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
        delete("{id?}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest, "Missing id")
            albumUseCase.deleteAlbum(id)
            call.respond(HttpStatusCode.OK)
        }
    }
}
