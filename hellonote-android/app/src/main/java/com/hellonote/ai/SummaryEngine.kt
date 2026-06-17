package com.hellonote.ai

import com.hellonote.data.TemplateEntity

sealed class SummaryResult {
    data class Success(val bullets: List<String>, val usedCloud: Boolean) : SummaryResult()
    data class Error(val message: String) : SummaryResult()
}

class SummaryEngine {

    private val cloudProvider = GeminiApiProvider()

    suspend fun summarize(text: String, template: TemplateEntity): SummaryResult {
        if (text.length < 30) return SummaryResult.Error("Text too short")

        val prompt = PromptBuilder.build(text, template)

        // Cloud AI path (Gemini API)
        if (cloudProvider.isConfigured) {
            return try {
                val bullets = cloudProvider.generate(prompt)
                if (bullets.isNotEmpty()) {
                    SummaryResult.Success(bullets, usedCloud = true)
                } else {
                    SummaryResult.Error("Empty response from AI")
                }
            } catch (e: Exception) {
                SummaryResult.Error("AI error: ${e.message}")
            }
        }

        return SummaryResult.Error("No AI provider configured. Add GEMINI_API_KEY to local.properties")
    }
}
