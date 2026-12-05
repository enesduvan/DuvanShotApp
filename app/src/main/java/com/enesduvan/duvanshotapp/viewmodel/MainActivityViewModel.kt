package com.enesduvan.duvanshotapp.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enesduvan.duvanshotapp.services.encryptionServices.EncryptionService
import com.enesduvan.duvanshotapp.services.imageservice.ImageOcrService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainActivityViewModel : ViewModel() {
    private val _selectedImageUri = MutableStateFlow<Uri?>(null)
    val selectedImageUri: StateFlow<Uri?> = _selectedImageUri.asStateFlow()

    private val _extractedText = MutableStateFlow<String?>(null)
    val extractedText: StateFlow<String?> = _extractedText.asStateFlow()

    private val imageOcrService = ImageOcrService()
    private val encryptionService = EncryptionService()

    fun onImageSelected(context : Context,uri: Uri?) {
        if (uri != null) {
            _selectedImageUri.value = uri
            imageOcrService.imageOcr(context, _selectedImageUri.value, onSuccess ={ result ->
                //resim yükleme compose gidilecek
                _extractedText.value = result.text
                viewModelScope.launch {
                    val encryptedText = encryptionService.encrypt(_extractedText.value.toString())
                    //text başarıyla alındı rooma kaydedilecek kayıtlı şifreli text üstünde
                    //işlem yapmaktansa ilk seferlik _extractedText üstünden regex yapılacak ilk seçimde
                    //roomdan çekilen işlemlerde şifreli test çözülüp yapılacak
                }
            }, onError = {
                //hata mesajı

                clearSelectedImage()
            })
        }
    }

    fun clearSelectedImage() {
        _selectedImageUri.value = null
    }
}