package com.example

import com.example.apiMusica.application.usecases.ArtistUseCase
import com.example.apiMusica.infrastructure.driven_adapters.InMemoryArtistRepository
import com.example.apiMusica.infrastructure.entry_points.artistRouting
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.routing.*
import io.ktor.server.testing.*
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.serialization.encodeToString

class ArtistRoutesTest {

    @Test
    fun testPostAndGetArtist() = testApplication {
        // Configure the test application
        application {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
            // Use the same routing structure as the main application
            routing {
                route("/api") {
                    val artistRepository = InMemoryArtistRepository()
                    val artistUseCase = ArtistUseCase(artistRepository)
                    artistRouting(artistUseCase)
                }
            }
        }

        // 1. Test POST to the correct URL
        val responsePost = client.post("/api/artistas") { // FIX: Correct URL
            contentType(ContentType.Application.Json)
            setBody(Json.encodeToString(mapOf("name" to "Test Artist", "genre" to "Test Genre")))
        }
        assertEquals(HttpStatusCode.Created, responsePost.status)

        // 2. Test GET from the correct URL
        val responseGet = client.get("/api/artistas") // FIX: Correct URL
        assertEquals(HttpStatusCode.OK, responseGet.status)
        val body = responseGet.bodyAsText()
        assertEquals(true, body.contains("Test Artist"))
    }
}
