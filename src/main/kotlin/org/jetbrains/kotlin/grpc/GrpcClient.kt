package org.jetbrains.kotlin.grpc

import io.grpc.ManagedChannel
import io.grpc.ManagedChannelBuilder
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.jetbrains.kotlin.FileChunk
import org.jetbrains.kotlin.FileService
import org.jetbrains.kotlin.server.FileServiceGrpcKt
import org.jetbrains.kotlin.toDomain
import org.jetbrains.kotlin.toProto

const val CHUNK_SIZE = 1024 * 1024 * 4 - 1024

class GrpcClient(val host: String, val port: Int) : FileService {

    val channel: ManagedChannel
            = ManagedChannelBuilder
        .forAddress(host, port)
        .let { builder ->
            if (host == "localhost") builder.usePlaintext() else builder.useTransportSecurity()
        }
        .build()


    val stub: FileServiceGrpcKt.FileServiceCoroutineStub = FileServiceGrpcKt.FileServiceCoroutineStub(channel)

    override fun communicate(files: Flow<FileChunk>): Flow<FileChunk> {
        return stub.communicate(files.map { it.toProto() }).map { it.toDomain() }
    }

}