package com.hellonote.ai

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.generationConfig
import com.hellonote.BuildConfig

class GeminiApiProvider {

    private val model by lazy {
        GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = BuildConfig.GEMINI_API_KEY,
            generationConfig = generationConfig {
                temperature = 0.2f
                maxOutputTokens = 256
            }
        )
    }

    val isConfigured: Boolean get() = BuildConfig.GEMINI_API_KEY.isNotBlank()

    // Raw response — let NativeProcessor parse bullets
    suspend fun generateRaw(prompt: String): String {
        val response = model.generateContent(prompt)
        return response.text ?: ""
    }

    suspend fun generate(prompt: String): List<String> {
        return PromptBuilder.parseBullets(generateRaw(prompt))
    }
}
