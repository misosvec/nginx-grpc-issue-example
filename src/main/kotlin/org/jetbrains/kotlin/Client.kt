package org.jetbrains.kotlin

import kotlinx.coroutines.flow.flow
import org.jetbrains.kotlin.grpc.CHUNK_SIZE
import org.jetbrains.kotlin.grpc.GrpcClient
import org.jetbrains.kotlin.`kotlinx-rpc`.KotlinxRpcClient
import java.io.File
import kotlin.time.Duration
import kotlin.time.TimeSource

suspend fun measureSuspend(block: suspend () -> Unit): Duration {
    val mark = TimeSource.Monotonic.markNow()
    block()
    return mark.elapsedNow()
}

suspend fun main(){
    val javaHome = System.getenv("JAVA_HOME")
    val localhost = "localhost"
    val wsRemoteHost = "nginx-issue-example-websockets.labs.jb.gg"
    val grpcRemoteHost = "nginx-issue-example-grpc.labs.jb.gg"
    val remotePort = 443

    val client = KotlinxRpcClient(wsRemoteHost, remotePort)
//    val client = GrpcClient(grpcRemoteHost, remotePort)

    val durations = mutableListOf<Duration>()
    for (i in 1..3) {
        durations.add(measureSuspend {
            client.communicate(
                flow {
                    // TODO, I'm sending files from JDK home directory, feel free to choose any file that takes a bit longer to send
                    File(javaHome).walkTopDown().forEach {
                        if (!it.exists() || it.isDirectory){
                            return@forEach
                        }
                        FixedSizeChunkingStrategy(CHUNK_SIZE).chunk(it.inputStream(), it.absolutePath).collect { chunk->
                            emit(FileChunk(chunk.filePath, chunk.content,chunk.isLast))
                        }
                    }
                }).collect { chunk ->
                println("client received chunk back from server, filepath: ${chunk.filePath}, isLast: ${chunk.isLast}")
            }
        })
        println("durations are $durations")
    }
}