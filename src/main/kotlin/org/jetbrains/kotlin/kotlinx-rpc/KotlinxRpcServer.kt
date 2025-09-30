package org.jetbrains.kotlin.`kotlinx-rpc`


import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.EmbeddedServer
import io.ktor.server.engine.embeddedServer
import io.ktor.server.routing.routing
import kotlinx.rpc.krpc.ktor.server.Krpc
import kotlinx.rpc.krpc.ktor.server.rpc

import io.ktor.server.netty.Netty
import io.ktor.server.netty.NettyApplicationEngine
import kotlinx.rpc.krpc.serialization.protobuf.protobuf
import kotlinx.serialization.ExperimentalSerializationApi
import org.jetbrains.kotlin.FileService
import org.jetbrains.kotlin.FileServiceImpl
import org.jetbrains.kotlin.Server


class KotlinxRpcServer: Server {

    private lateinit var server: EmbeddedServer<NettyApplicationEngine, NettyApplicationEngine.Configuration>

    @OptIn(ExperimentalSerializationApi::class)
    fun Application.module() {
        install(Krpc)

        routing {
            rpc("/communicate") {
                rpcConfig {
                    serialization {
                        protobuf {  }
                    }
                }
                registerService<FileService> { FileServiceImpl() }
            }
        }
    }

    override fun start(port: Int) {
        server = embeddedServer(Netty, port) {
            module()
        }
        println("WebSockets server is running: localhost:${port}")
        server.start(wait = true)
    }

}