package com.kreggscode.italianalphabets.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.italianalphabets.data.remote.ChatCompletionRequest
import com.kreggscode.italianalphabets.data.remote.ChatMessage
import com.kreggscode.italianalphabets.data.remote.RetrofitInstance
import com.kreggscode.italianalphabets.data.repository.ItalianDataRepository
import com.kreggscode.italianalphabets.domain.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()
    
    private val _alphabet = MutableStateFlow<List<ItalianLetter>>(emptyList())
    val alphabet: StateFlow<List<ItalianLetter>> = _alphabet.asStateFlow()
    
    private val _foreignLetters = MutableStateFlow<List<ItalianLetter>>(emptyList())
    val foreignLetters: StateFlow<List<ItalianLetter>> = _foreignLetters.asStateFlow()
    
    private val _accentMarks = MutableStateFlow<List<ItalianAccentMark>>(emptyList())
    val accentMarks: StateFlow<List<ItalianAccentMark>> = _accentMarks.asStateFlow()
    
    private val _featureCards = MutableStateFlow<List<FeatureCard>>(emptyList())
    val featureCards: StateFlow<List<FeatureCard>> = _featureCards.asStateFlow()
    
    private val _commonPhrases = MutableStateFlow<List<ItalianWord>>(emptyList())
    val commonPhrases: StateFlow<List<ItalianWord>> = _commonPhrases.asStateFlow()
    
    private val _aiResponse = MutableStateFlow<String>("")
    val aiResponse: StateFlow<String> = _aiResponse.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()
    
    init {
        loadData()
    }
    
    private fun loadData() {
        _alphabet.value = ItalianDataRepository.getItalianAlphabet()
        _foreignLetters.value = ItalianDataRepository.getForeignLetters()
        _accentMarks.value = ItalianDataRepository.getAccentMarks()
        _featureCards.value = ItalianDataRepository.getFeatureCards()
        _commonPhrases.value = ItalianDataRepository.getCommonPhrases()
    }
    
    fun toggleTheme() {
        _isDarkMode.value = !_isDarkMode.value
    }
    
    fun askAI(prompt: String, context: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val fullPrompt = if (context.isNotEmpty()) {
                    "$context\n\n$prompt"
                } else {
                    prompt
                }
                
                val request = ChatCompletionRequest(
                    model = "openai",
                    messages = listOf(
                        ChatMessage(
                            role = "system",
                            content = "You are an expert Italian language teacher. Provide detailed, accurate explanations about Italian alphabet, pronunciation, accents, and grammar. Always include IPA notation and examples."
                        ),
                        ChatMessage(
                            role = "user",
                            content = fullPrompt
                        )
                    ),
                    temperature = 1.0f,  // ALWAYS 1.0 as specified
                    maxTokens = 1000
                )
                
                val response = RetrofitInstance.api.getChatCompletion(request)
                _aiResponse.value = response.choices.firstOrNull()?.message?.content ?: "No response"
            } catch (e: Exception) {
                _aiResponse.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun sendChatMessage(message: String) {
        viewModelScope.launch {
            val userMessage = ChatMessage("user", message)
            _chatMessages.value = _chatMessages.value + userMessage
            _isLoading.value = true
            
            try {
                val request = ChatCompletionRequest(
                    model = "openai",
                    messages = listOf(
                        ChatMessage(
                            role = "system",
                            content = "You are a helpful Italian language assistant. Answer questions about Italian alphabet, pronunciation, grammar, and culture."
                        )
                    ) + _chatMessages.value,
                    temperature = 1.0f,  // ALWAYS 1.0
                    maxTokens = 1000
                )
                
                val response = RetrofitInstance.api.getChatCompletion(request)
                val aiMessage = response.choices.firstOrNull()?.message 
                    ?: ChatMessage("assistant", "No response")
                _chatMessages.value = _chatMessages.value + aiMessage
            } catch (e: Exception) {
                val errorMessage = ChatMessage("assistant", "Error: ${e.message}")
                _chatMessages.value = _chatMessages.value + errorMessage
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun clearChat() {
        _chatMessages.value = emptyList()
    }
}
