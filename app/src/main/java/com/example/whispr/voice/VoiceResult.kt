package com.example.whispr.voice

sealed class VoiceResult {
    object Idle : VoiceResult()
    object Listening : VoiceResult()
    data class Partial(val text: String) : VoiceResult()
    data class Final(val text: String) : VoiceResult()
    data class Error(val message: String) : VoiceResult()
}