package com.example.navigation_drawwer.Screen

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val isAgentResponse: Boolean = false
)
