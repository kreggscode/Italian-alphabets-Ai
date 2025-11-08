package com.kreggscode.italianalphabets.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface PollinationsApiService {
    
    @GET("{prompt}")
    suspend fun getSimpleText(
        @Path("prompt", encoded = true) prompt: String,
        @Query("model") model: String = "openai",
        @Query("temperature") temperature: Float = 1.0f,
        @Query("seed") seed: Int? = null
    ): String
    
    @POST("openai")
    suspend fun getChatCompletion(
        @Body request: ChatCompletionRequest
    ): ChatCompletionResponse
}

data class ChatCompletionRequest(
    val model: String = "openai",
    val messages: List<ChatMessage>,
    val temperature: Float = 1.0f,  // ALWAYS 1.0 as specified
    @SerializedName("max_tokens")
    val maxTokens: Int = 1000,
    val stream: Boolean = false
)

data class ChatMessage(
    val role: String,  // "system", "user", "assistant"
    val content: String
)

data class ChatCompletionResponse(
    val id: String? = null,
    val choices: List<Choice>,
    val created: Long? = null,
    val model: String? = null
)

data class Choice(
    val message: ChatMessage,
    val index: Int = 0,
    @SerializedName("finish_reason")
    val finishReason: String? = null
)
