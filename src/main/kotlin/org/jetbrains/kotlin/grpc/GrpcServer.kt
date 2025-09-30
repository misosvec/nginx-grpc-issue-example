package org.jetbrains.kotlin.grpc

import io.grpc.Server
import io.grpc.ServerBuilder

class GrpcServer : org.jetbrains.kotlin.Server{

    override fun start(port: Int) {
        val server: Server =
            ServerBuilder
                .forPort(port)
                .maxInboundMessageSize(17 * 1024 * 1024)
                .addService(
                    GrpcFileService()
                ).build()

        server.start()
        println("gRPC server running on port $port")
        server.awaitTermination()
    }

}