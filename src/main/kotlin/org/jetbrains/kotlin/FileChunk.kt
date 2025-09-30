package org.jetbrains.kotlin

import com.google.protobuf.kotlin.toByteString
import kotlinx.serialization.Serializable
import org.jetbrains.kotlin.server.FileChunkProto

@Serializable
class FileChunk(
    val filePath: String,
    val content: ByteArray,
    val isLast: Boolean
)

fun FileChunk.toProto(): FileChunkProto {
    return FileChunkProto.newBuilder()
        .setFilePath(filePath)
        .setContent(content.toByteString())
        .setIsLast(isLast)
        .build()
}

fun FileChunkProto.toDomain(): FileChunk {
    return FileChunk(filePath, content.toByteArray(), isLast)
}