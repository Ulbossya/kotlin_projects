package com.example.firstproject.data

import com.example.firstproject.model.Message

class MessageRepository {
    fun getMessage(): Message {
        return Message("Hello MVVM! Бұл бірінші жобам")
    }
}
