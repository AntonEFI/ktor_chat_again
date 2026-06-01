package com.example.di

import com.example.data.MessageDataSource
import com.example.data.MessageDataSourceImpl
import com.example.room.RoomController
import org.koin.dsl.module
import org.litote.kmongo.coroutine.coroutine

val mainModule = module {

    //single для синглтона
    single {
        org.litote.kmongo.reactivestreams.KMongo.createClient()
            .coroutine
            .getDatabase(name = "message_db_yt")
    }

    //Теперь наш источник данных для сообщений
    single<MessageDataSource> {
        MessageDataSourceImpl(db = get())
    }

    single {
        RoomController(messageDataSource = get())
    }
}