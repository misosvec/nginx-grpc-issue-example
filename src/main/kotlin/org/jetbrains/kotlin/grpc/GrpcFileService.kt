package org.jetbrains.kotlin.grpc

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.jetbrains.kotlin.FileServiceImpl
import org.jetbrains.kotlin.server.FileChunkProto
import org.jetbrains.kotlin.server.FileServiceGrpcKt
import org.jetbrains.kotlin.toDomain
import org.jetbrains.kotlin.toProto

class GrpcFileService() : FileServiceGrpcKt.FileServiceCoroutineImplBase() {

    val impl = FileServiceImpl()
    override fun communicate(requests: Flow<FileChunkProto>): Flow<FileChunkProto> {
        return impl.communicate(requests.map { it.toDomain() }).map { it.toProto() }
    }

}