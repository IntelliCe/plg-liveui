package com.csquared.plgliveui

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.net.Inet4Address
import java.net.NetworkInterface

private const val TAG = "KtorClient"

val KtorClient by lazy {
    HttpClient(CIO) {
        install(ContentNegotiation) {
            json()
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 1000
        }
    }
}

var LanServer: String? = null
    private set

suspend fun scanLanServer(port: Int = 10880): String? {
    val lanIps = mutableListOf<String>()
    val interfaces = NetworkInterface.getNetworkInterfaces()
    while (interfaces?.hasMoreElements() == true) {
        val addresses = interfaces.nextElement().inetAddresses
        while (addresses?.hasMoreElements() == true) {
            val addr = addresses.nextElement()
            (addr as? Inet4Address)?.hostAddress?.let { lanIps.add(it) }
        }
    }
    lanIps.remove("127.0.0.1")
    val lanIpPrefixes = lanIps.map { ip ->
        ip.split(".").take(3).joinToString(separator = ".") { it }
    }
    val found = CompletableDeferred<String?>()
    lanIpPrefixes.forEach { prefix ->
        for (i in 1..254) {
            CoroutineScope(Dispatchers.IO).launch {
                val url = "http://${prefix}.${i}:${port}/ping"
                Log.d(TAG, "scanLanServer: scanning $url")
                try {
                    if (found.isCompleted) return@launch
                    val response: HttpResponse = KtorClient.get(url)
                    if (response.status.value == 200) {
                        found.complete("http://${prefix}.${i}:$port/")
                    }
                } catch (_: Exception) {
                }
            }
        }
    }
    return withTimeoutOrNull(10000) {
        found.await()?.apply { LanServer = this }
    }
}