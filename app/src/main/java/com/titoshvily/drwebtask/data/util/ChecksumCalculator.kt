package com.titoshvily.drwebtask.data.util

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.security.MessageDigest

interface ChecksumCalculator {
    suspend fun calculate(filePath: String): String
}

class SHA256ChecksumCalculator : ChecksumCalculator {
    override suspend fun calculate(filePath: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val digest = MessageDigest.getInstance("SHA-256")
                File(filePath).inputStream().use { input ->
                    val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                    var bytesRead = input.read(buffer)

                    while (bytesRead >= 0) {
                        digest.update(buffer, 0, bytesRead)
                        bytesRead = input.read(buffer)
                    }
                }
                digest.digest().joinToString("") { "%02x".format(it) }
            } catch (e: Exception) {
                "Error calculating checksum"
            }
        }
    }
}