package com.example.data.model

import kotlinx.serialization.Serializable
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.types.ObjectId

@Serializable//For serialization to  send this message in json
data class Message(
    val text: String,
    val userName: String,
    val timeStamp: Long,

    @BsonId
    val id: String = ObjectId().toString()//Yes this is right type
)