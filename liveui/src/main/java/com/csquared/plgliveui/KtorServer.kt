package com.csquared.plgliveui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.csquared.plgliveui.common.Packet
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun KtorServerUpdateScope(scope: suspend (Packet) -> Unit) {
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            startKtorServer(scope)
        }
    }
}

private fun startKtorServer(scope: suspend (Packet) -> Unit) {
    embeddedServer(Netty, port = 10880) {
        install(ContentNegotiation) {
            json()
        }
        routing {
            get("/ping") {
                call.respond("pong")
            }
            post("/updateState") {
                val packet = call.receive<Packet>()
                println("Received data: $packet")
                scope(packet)
            }
        }
    }.start(wait = true)
}