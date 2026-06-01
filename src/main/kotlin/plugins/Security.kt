package com.example.plugins

import com.example.session.ChatSession
import io.ktor.server.application.*
import io.ktor.server.sessions.*
import io.ktor.util.generateNonce

fun Application.configureSecurity() {

    install(Sessions) {
        cookie<ChatSession>("SESSION") {}
    }

    intercept(ApplicationCallPipeline.ApplicationPhase.Plugins){//Возможно не то, использовалось Features
        if (call.sessions.get<ChatSession>() == null){//Если нет сессий для конкретного пользователя

            val username = call.parameters["username"] ?: "Guest"//TODO посмотреть, чтобы везде было написано именно username
            //val sessionId = call.parameters["sessionId"]

            //call.sessions.set(ChatSession(username = username, sessionId = sessionId))//на самом деле нам нужно генерировать sessionId
            call.sessions.set(ChatSession(username = username, sessionId = generateNonce()))
        }
    }

}

//cookie.extensions["SameSite"] = "lax"

//Дальше самая сложная часть построения маршрутов