package com.example.data

import com.example.data.model.Message
import org.litote.kmongo.coroutine.CoroutineDatabase

class MessageDataSourceImpl(
    private val db: CoroutineDatabase
): MessageDataSource {
    //Образец базы данных который использует db для записи и чтения
    private val messages = db.getCollection<Message>()//Якобы MongoDb создает эту коллекцию ключ значения для нас

    override suspend fun getAllMessages(): List<Message> {
        return messages.find().descendingSort(Message::timeStamp).toList()//Отсортировали по времени
    }

    override suspend fun insertMessage(message: Message) {
        messages.insertOne(message)//Ну тут всё понятно
    }
}