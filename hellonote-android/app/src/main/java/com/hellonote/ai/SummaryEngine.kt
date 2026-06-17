package com.hellonote.ai

import com.hellonote.`native`.NativeProcessor
import com.hellonote.data.TemplateEntity

sealed class SummaryResult {
    data class Success(val bullets: List<String>, val usedCloud: Boolean) : SummaryResult()
    data class Error(val message: String) : SummaryResult()
}

class SummaryEngine {

    private val cloudProvider = GeminiApiProvider()

    suspend fun summarize(text: String, template: TemplateEntity): SummaryResult {
        // Native preprocessing — clean and validate text
        val cleaned = NativeProcessor.safeClean(text)
        if (!NativeProcessor.safeIsMeaningful(cleaned)) {
            return SummaryResult.Error("Text too short or not meaningful")
        }

        // Truncate to 8000 chars via native (preserves word boundaries)
        val input = NativeProcessor.safeTruncate(cleaned, 8000)

        // Path 1: Cloud AI (Gemini API)
        if (cloudProvider.isConfigured) {
            return try {
                val prompt = PromptBuilder.build(input, template)
                val rawResponse = cloudProvider.generateRaw(prompt)
                // Use native bullet parser on AI response
                val bullets = NativeProcessor.safeParseBullets(rawResponse)
                if (bullets.isNotEmpty()) {
                    SummaryResult.Success(bullets, usedCloud = true)
                } else {
                    // AI returned something unparseable — fall through to offline
                    offlineFallback(input, template)
                }
            } catch (e: Exception) {
                // Network error — fall through to offline
                offlineFallback(input, template)
            }
        }

        // Path 2: Offline extractive summarizer (native TF-IDF)
        return offlineFallback(input, template)
    }

    private fun offlineFallback(text: String, template: TemplateEntity): SummaryResult {
        if (!NativeProcessor.isAvailable) {
            return SummaryResult.Error("No AI available. Add GEMINI_API_KEY to local.properties.")
        }

        val bullets = NativeProcessor.safeExtractSummary(text, template.bulletCount)
        return if (bullets.isNotEmpty()) {
            SummaryResult.Success(bullets, usedCloud = false)
        } else {
            SummaryResult.Error("Could not extract summary from text")
        }
    }
}
