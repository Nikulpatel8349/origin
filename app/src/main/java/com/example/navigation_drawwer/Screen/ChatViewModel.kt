package com.example.navigation_drawwer.Screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages = _messages.asStateFlow()// iski valu padhi bs ja skti hai

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val apiKey = ""

    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = apiKey
    )

    fun sendMessage(text: String, isAgentMode: Boolean) {
        if (text.isBlank()) return

        val userMessage = ChatMessage(text, isUser = true)
        _messages.value = _messages.value + userMessage
        _isLoading.value = true


        val systemPrompt = if (isAgentMode) {
            "You are a Security Agent. Analyze if the text/URL is safe. Provide Risk Score (%), Reason, and Recommendation. Respond in the same language as the user's input. Be very critical and alert the user if something looks like a scam."
        } else {
            "You are a helpful AI Assistant. Respond in the same language as the user's input."
        }

        val fullPrompt = "$systemPrompt\nUser Input: $text"

        viewModelScope.launch {
            try {
                val response = generativeModel.generateContent(fullPrompt)
                val aiResponse = ChatMessage(
                    text = response.text ?: "AI ki taraf se koi jawab nahi mila.",
                    isUser = false,
                    isAgentResponse = isAgentMode
                )
                _messages.value = _messages.value + aiResponse
            } catch (e: Exception) {
                _messages.value = _messages.value + ChatMessage("Galti: ${e.message}", false)
            } finally {
                _isLoading.value = false
            }
        }
    }
}
