package com.example.routes

import com.example.room.MemberAlreadyExistsException
import com.example.room.RoomController
import com.example.session.ChatSession
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.channels.consumeEach

fun Route.chatSocket(roomController: RoomController){

    webSocket(path = "/chat-socket") {
        val session = call.sessions.get<ChatSession>()

        if (session == null){
            //Закрывает это webSocket соединение
            close(CloseReason(CloseReason.Codes.VIOLATED_POLICY, message = "No session."))
            return@webSocket//Выходим из этого webSocket блока
        }else{
            try {
                roomController.onJoin(
                    username = session.username,
                    sessionId = session.sessionId,
                    socket = this//Вот почему здесь this
                )
                //Вызывается каждый раз когда вызывается в webSockets
                incoming.consumeEach { frame ->
                    if (frame is Frame.Text){
                        roomController.sendMessage(
                            senderUserName = session.username,
                            message = frame.readText()
                        )//40.54
                    }
                }
            }catch (e: MemberAlreadyExistsException){//Почему мы используем вот эту ошибку?
                call.respond(HttpStatusCode.Conflict)//Вот здесь может быть ошибка
            }catch (e: Exception){
                e.printStackTrace()
            }finally {
                //Что мы хотим делать в не зависимости от того, удалось или нет пройти по маршруту

                roomController.tryDisconnect(session.username)
            }
        }
    }
}

fun Route.getAllMessages(roomController: RoomController){
    get("/messages"){
        call.respond(
            status = HttpStatusCode.OK,
            message = roomController.getAllMessages())
    }
}