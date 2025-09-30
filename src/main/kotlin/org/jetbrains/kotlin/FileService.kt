package org.jetbrains.kotlin

import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.annotations.Rpc

@Rpc
interface FileService{
    fun communicate(files: Flow<FileChunk>): Flow<FileChunk>
}