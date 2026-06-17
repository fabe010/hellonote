#pragma once
#include <string>
#include <vector>
#include <unordered_map>

namespace hellonote {

struct Token {
    std::string word;
    size_t sentence_idx;
};

// Clean and normalize raw text
std::string clean_text(const std::string& text);

// Truncate to max_chars, breaking at word boundary
std::string truncate_text(const std::string& text, size_t max_chars);

// Split into sentences on . ! ? \n
std::vector<std::string> split_sentences(const std::string& text);

// Lowercase + remove punctuation
std::string normalize_word(const std::string& word);

// Split string into words
std::vector<std::string> tokenize(const std::string& text);

// Remove common English stop words
std::vector<std::string> remove_stop_words(const std::vector<std::string>& words);

// Compute term frequency for a sentence
std::unordered_map<std::string, double> term_frequency(const std::vector<std::string>& words);

// True if text is worth processing: >= min_chars and contains alpha chars
bool is_meaningful(const std::string& text, size_t min_chars = 40);

// Parse bullet lines from AI response (handles •, -, *, numbered)
std::vector<std::string> parse_bullet_response(const std::string& response);

// Trim leading/trailing whitespace
std::string trim(const std::string& s);

} // namespace hellonote
