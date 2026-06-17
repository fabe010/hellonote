package com.hellonote.ai

import com.hellonote.data.TemplateEntity

object PromptBuilder {
    fun build(text: String, template: TemplateEntity): String {
        val truncated = text.take(8000)
        return """
You are a meeting assistant. Extract the most important points from the text below.

Output format: exactly ${template.bulletCount} bullet points.
- Each bullet: maximum 12 words
- No preamble, no "Here are the bullets:", no numbering
- Start each line with the bullet text directly
- Focus on: ${template.focusHint}

Text:
$truncated

Bullets:
        """.trimIndent()
    }

    fun parseBullets(raw: String): List<String> {
        return raw.lines()
            .map { it.trim().removePrefix("•").removePrefix("-").removePrefix("*").trim() }
            .filter { it.isNotBlank() && it.length > 3 }
            .take(7)
    }
}
