package org.jetbrains.kotlin

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow

class FileServiceImpl: FileService {

    override fun communicate(files: Flow<FileChunk>): Flow<FileChunk> {
        return channelFlow {
            files.collect {
                // just send chunk back to client
                println("server received chunk from file: ${it.filePath}")
                send(it)
            }
        }
    }
}