package com.raithavarta.ui.expert

import android.content.Context
import android.net.Uri
import java.io.File

/** Copies picked content into app cache because gallery provider paths are not stable file paths. */
object UriPathResolver {
    fun resolve(context: Context, uri: Uri): String {
        val file = File(context.cacheDir, "leaf_${System.currentTimeMillis()}.jpg")
        context.contentResolver.openInputStream(uri).use { input -> file.outputStream().use { output -> requireNotNull(input) { "Cannot read selected image." }.copyTo(output) } }
        return file.absolutePath
    }
}
