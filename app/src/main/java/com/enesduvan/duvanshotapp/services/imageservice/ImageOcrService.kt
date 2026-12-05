
package com.enesduvan.duvanshotapp.services.imageservice

import android.content.Context
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

class ImageOcrService {

    private val recognizer = TextRecognition.getClient(
        TextRecognizerOptions.DEFAULT_OPTIONS
    )

    fun imageOcr(
        context: Context,
        uri: Uri?,
        onSuccess: (Text) -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            val image = InputImage.fromFilePath(context, uri!!)

            recognizer.process(image)
                .addOnSuccessListener { result ->
                    onSuccess(result)
                }
                .addOnFailureListener { exception ->
                    onError(exception)
                }

        } catch (e: Exception) {
            onError(e)
        }
    }

    fun close() {
        recognizer.close()
    }
}
