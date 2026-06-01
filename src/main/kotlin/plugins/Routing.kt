package com.example.plugins

import com.example.plugins.Articles
import com.example.session.ChatSession
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.resources.get
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import io.ktor.server.sessions.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Anton DUDE DUDE ВГВУ!")
        }
//        get<Articles> { article ->
//            // Get all articles ...
//            call.respond("List of articles sorted starting from ${article.sort}")
//        }
//        webSocket("/ws") { // websocketSession
//            for (frame in incoming) {
//                if (frame is Frame.Text) {
//                    val text = frame.readText()
//                    outgoing.send(Frame.Text("YOU SAID: $text"))
//                    if (text.equals("bye", ignoreCase = true)) {
//                        close(CloseReason(CloseReason.Codes.NORMAL, "Client said BYE"))
//                    }
//                }
//            }
//        }
//        get("/json/kotlinx-serialization") {
//            call.respond(mapOf("Anton" to "Dude"))
//        }
//        get("/session/increment") {
//            val session = call.sessions.get<ChatSession>() ?: ChatSession()
//            call.sessions.set(session.copy(count = session.count + 1))
//            call.respondText("Counter is ${session.count}. Refresh to increment.")
//        }
    }
}