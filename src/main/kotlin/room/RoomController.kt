package com.example.room

import com.example.data.MessageDataSource
import com.example.data.model.Message
import io.ktor.websocket.*
import kotlinx.serialization.json.Json
import java.util.concurrent.ConcurrentHashMap

class RoomController(
    private val messageDataSource: MessageDataSource
) {

    private val members = ConcurrentHashMap<String, Member>()//Чтобы избежать состояния гонки

    //Я так понимаю функция присоединения.
    fun onJoin(
        username: String,
        sessionId: String,
        socket: WebSocketSession
    ){
        //Хотим проверить существует ли этот пользователь в чате
        if (members.containsKey(username)){
            throw MemberAlreadyExistsException()
        }//В чем разница между contains и containsKey?

        members[username] = Member(
            userName = username,
            sessionId = sessionId,
            socket = socket
        )
    }

    suspend fun sendMessage(
        senderUserName: String,
        message: String
    ){
        //Для каждого участника
        members.values.forEach{ member ->
            val messageEntity = Message(
                text = message,
                userName = senderUserName,
                timeStamp = System.currentTimeMillis()
            )

            messageDataSource.insertMessage(message = messageEntity)

            val parsedMessage = Json.encodeToString(messageEntity)

            member.socket.send(Frame.Text(parsedMessage))//Frame - может быть чем угодно, что мы отправляем через сокеты
        }
    }

    suspend fun getAllMessages(): List<Message>{
        return messageDataSource.getAllMessages()
    }

    suspend fun tryDisconnect(userName: String){
        members[userName]?.socket?.close()//Удивительно но видимо мы для пользователя закрываем cокет. Закрываем соединение с этим конкретным пользователем.

        if (members.containsKey(userName)){//А затем получается удаляем из комнаты
            members.remove(userName)
        }
    }

    //Дальше настройка сессий, потому что при каждом подключении к серверу, нам нужно настраивать сессию

}