package com.example

//import org.koin.ktor.ext.Koin
//import org.koin.ktor.ext.modules

import com.example.di.mainModule
import com.example.plugins.*
import io.ktor.server.application.*
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

//fun main(args: Array<String>): Unit
//        = io.ktor.server.netty.EngineMain.main(args)

//fun main(){
//    embeddedServer(Netty, port = 8080, host = "0.0.0.0"){
//        module()
//    }.start(wait = true)
//}


//TODO попробуй перейтив на jdk 24
fun main(args: Array<String>) = io.ktor.server.netty.EngineMain.main(args)

fun Application.module(){
    //Koin

    install(Koin){
        slf4jLogger()
        modules(mainModule)
    }

    configureSerialization()
    configureSecurity()
    configureWebsockets()
    configureResources()
    configureRouting()
}
//f
/*
http://127.0.0.1:8080
*/

//https://www.mongodb.com/try/download/community
//Использовать Американский Прокси

//20 минут остановился

/*
Старый вариант кода
application {
    modules = [
        install(Koin){
            modules(mainModule)
        }
      com.example.plugins.SerializationKt.configureSerialization
      com.example.plugins.SecurityKt.configureSecurity
      com.example.plugins.WebsocketsKt.configureWebsockets
      com.example.plugins.ResourcesKt.configureResources
      com.example.plugins.RoutingKt.configureRouting
    ]
  }
*/