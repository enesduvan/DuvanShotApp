package com.enesduvan.duvanshotapp.services.imageservice

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class getImageFromGallery() {
    @Composable
    fun PickPhotoWithoutPermission() {
        var selectedUri by remember { mutableStateOf<Uri?>(null) }

        val photoPickerLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia()
        ) { uri ->
            selectedUri = uri
        }

        Column {
            Button(onClick = {
                photoPickerLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }) {
                Text("İzin İstemeden Fotoğraf Seç")
            }

            selectedUri?.let { uri ->
                AsyncImage(model = uri, contentDescription = null)
            }
        }
    }

    @Composable
    fun AsyncImage(model: Uri, contentDescription: Nothing?) {
    }

}