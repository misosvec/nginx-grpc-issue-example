package org.jetbrains.kotlin
import org.jetbrains.kotlin.grpc.GrpcServer
import org.jetbrains.kotlin.`kotlinx-rpc`.KotlinxRpcServer

interface Server{
    fun start(port: Int)
}

fun main(){
    val port = 8000
    val implEnv = System.getenv("IMPL_TYPE") ?: "WEB_SOCKET"
    val server = when(implEnv){
        "GRPC" -> GrpcServer()
        "WEB_SOCKETS" -> KotlinxRpcServer()
        else -> throw IllegalArgumentException("Unknown impl type: $implEnv")
    }
    server.start(port)
}