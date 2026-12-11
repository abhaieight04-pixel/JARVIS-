package com.jarvis.assistant

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel

data class ChatMessage(val fromUser: Boolean, val text: String)

class ChatViewModel(app: Application) : AndroidViewModel(app) {

    val messages = mutableStateListOf(
        ChatMessage(false, "JARVIS online. Type \"help\" to see what I can do.")
    )

    fun send(input: String) {
        val text = input.trim()
        if (text.isEmpty()) return
        messages.add(ChatMessage(true, text))
        messages.add(ChatMessage(false, CommandProcessor.reply(getApplication(), text)))
    }
}
