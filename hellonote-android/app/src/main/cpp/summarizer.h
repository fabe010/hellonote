#pragma once
#include <string>
#include <vector>

namespace hellonote {

struct SummaryConfig {
    int  max_bullets  = 5;
    int  max_words    = 12;     // max words per bullet
    bool capitalize   = true;
};

// Extractive TF-IDF summarizer — fully offline, no network needed.
// Returns up to config.max_bullets key sentences from text.
std::vector<std::string> extractive_summarize(
    const std::string& text,
    const SummaryConfig& config = {}
);

// Format sentences as concise bullet strings (trim to max_words)
std::vector<std::string> format_bullets(
    const std::vector<std::string>& sentences,
    int max_words
);

} // namespace hellonote
