package com.example.firstproject.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.firstproject.data.MessageRepository

class MainViewModel : ViewModel() {

    private val repository = MessageRepository()

    // Compose UI бақылайтын state
    var message by mutableStateOf("Жүктелуде...")
        private set

    fun loadMessage() {
        message = repository.getMessage().text
    }
}
