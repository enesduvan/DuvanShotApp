package com.enesduvan.duvanshotapp.screens

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainActivityViewModel : ViewModel() {
    private val _selectedImageUri = MutableStateFlow<Uri?>(null)
    val selectedImageUri: StateFlow<Uri?> = _selectedImageUri.asStateFlow()

    fun onImageSelected(uri: Uri?) {
        if (uri != null) {
            _selectedImageUri.value = uri
            //seçilen resim alındı
            Log.d("MainActivityViewModel", "Seçilen resim: $uri")
        }
    }

    fun clearSelectedImage() {
        _selectedImageUri.value = null
    }
}