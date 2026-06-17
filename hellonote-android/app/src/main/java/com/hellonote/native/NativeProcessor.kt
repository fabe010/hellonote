package com.hellonote.`native`

/**
 * JNI bridge to native text processing (libhellonote.so).
 * Falls back gracefully when library not loaded.
 */
object NativeProcessor {

    private var loaded = false

    init {
        loaded = try {
            System.loadLibrary("hellonote")
            true
        } catch (_: UnsatisfiedLinkError) {
            false
        }
    }

    val isAvailable: Boolean get() = loaded

    // Returns true if text is worth summarizing (≥40 chars, contains words)
    external fun isMeaningfulText(text: String): Boolean

    // Clean whitespace / normalize text
    external fun cleanText(text: String): String

    // Truncate to maxChars at word boundary
    external fun truncateText(text: String, maxChars: Int): String

    // Parse AI response into bullet strings (handles •, -, *, 1.)
    external fun parseBullets(aiResponse: String): Array<String>

    // Offline extractive TF-IDF summarizer — no network, no AI needed
    external fun extractiveSummarize(
        text: String,
        maxBullets: Int = 5,
        maxWords: Int = 12
    ): Array<String>

    // Safe wrappers — return sensible defaults when .so not loaded

    fun safeIsMeaningful(text: String): Boolean =
        if (loaded) isMeaningfulText(text) else text.length >= 40

    fun safeClean(text: String): String =
        if (loaded) cleanText(text) else text.trim()

    fun safeTruncate(text: String, maxChars: Int): String =
        if (loaded) truncateText(text, maxChars)
        else if (text.length <= maxChars) text
        else text.substring(0, text.lastIndexOf(' ', maxChars).takeIf { it > 0 } ?: maxChars) + "..."

    fun safeParseBullets(aiResponse: String): List<String> =
        if (loaded) parseBullets(aiResponse).toList()
        else aiResponse.lines()
            .map { it.trimStart('-', '*', '•', ' ').trim() }
            .filter { it.length > 4 }

    fun safeExtractSummary(text: String, maxBullets: Int = 5): List<String> =
        if (loaded) extractiveSummarize(text, maxBullets, 12).toList()
        else emptyList()
}
