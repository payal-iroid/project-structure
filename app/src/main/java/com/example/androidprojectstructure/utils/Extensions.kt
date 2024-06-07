package com.gameon.mobile.app.utils

import android.content.Context
import android.net.Uri
import okhttp3.ResponseBody
import org.json.JSONObject
import java.io.File

fun ResponseBody?.extractError(): String {
    return try {
        if (this != null) JSONObject(this.charStream().readText()).getString("message") else "something went wrong."
    } catch (e: Exception) {
        this?.string() ?: "something went wrong."
    }
}

fun Uri.toFile(context: Context): File? {
    val inputStream = context.contentResolver.openInputStream(this)
    val tempFile = File.createTempFile("temp", ".jpg")
    return try {
        tempFile.outputStream().use { fileOut ->
            inputStream?.copyTo(fileOut)
        }
        tempFile.deleteOnExit()
        inputStream?.close()
        tempFile
    } catch (e: Exception) {
        null
    }
}

/**
 * This is scope function like (let, also and run etc)
 * it will execute any things inside its body on true
 * e.x -> true.ifTrue{ //T0DO }
 **/

inline fun Boolean.ifTrue(block: (Boolean) -> Unit) {
    if (this) {
        block(true)
    }
}

/**
 * This will take string and return eclipse string as per the length user have provided.
 * e.x -> "Hello".smartEclipse(2) output: Hel...
 * */
fun String?.smartEclipse(length: Int): String? {
    if (this.isNullOrEmpty() || this.isBlank() || length <= 0) return null
    return if (length >= this.length) this else "${this.take(length)}..."
}



fun String.extractNumberFromStringPattern(pattern: String): Int {
    val regex = Regex(pattern)
    val match = regex.find(this)
    return match?.groupValues?.get(1)?.toInt() ?: -1
}

