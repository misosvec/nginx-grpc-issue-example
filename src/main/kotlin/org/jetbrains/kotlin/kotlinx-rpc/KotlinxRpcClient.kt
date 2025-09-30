package org.jetbrains.kotlin.`kotlinx-rpc`

import io.ktor.client.HttpClient
import io.ktor.http.URLProtocol
import io.ktor.http.encodedPath
import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.krpc.ktor.client.KtorRpcClient
import kotlinx.rpc.krpc.ktor.client.installKrpc
import kotlinx.rpc.krpc.ktor.client.rpc
import kotlinx.rpc.krpc.ktor.client.rpcConfig
import kotlinx.rpc.krpc.serialization.protobuf.protobuf
import kotlinx.rpc.withService
import kotlinx.serialization.ExperimentalSerializationApi
import org.jetbrains.kotlin.FileChunk
import org.jetbrains.kotlin.FileService

class KotlinxRpcClient(
    val host: String,
    val port: Int
): FileService {

    val ktorClient = HttpClient {
        installKrpc {
            waitForServices = true
        }
    }

    @OptIn(ExperimentalSerializationApi::class)
    val client: KtorRpcClient = ktorClient.rpc {
        url {
            host = this@KotlinxRpcClient.host
            port = this@KotlinxRpcClient.port
            port = port
            encodedPath = "communicate"
        }
        url {
            val useTls = port == 443
            protocol = if (useTls) URLProtocol.WSS else URLProtocol.WS
            host = this@KotlinxRpcClient.host
            port = this@KotlinxRpcClient.port
            encodedPath = "/communicate"
        }
        rpcConfig {
            serialization {
               protobuf {}
            }
        }
    }

    private val fileService: FileService = client.withService<FileService>()

    override fun communicate(files: Flow<FileChunk>): Flow<FileChunk> {
        return fileService.communicate(files)
    }


}