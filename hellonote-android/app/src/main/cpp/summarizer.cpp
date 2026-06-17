#include "summarizer.h"
#include "text_processor.h"
#include <algorithm>
#include <cmath>
#include <sstream>
#include <unordered_map>

namespace hellonote {

// Score each sentence by average TF-IDF of its content words
static std::vector<double> score_sentences(
    const std::vector<std::string>& sentences,
    const std::unordered_map<std::string, double>& idf
) {
    std::vector<double> scores(sentences.size(), 0.0);

    for (size_t i = 0; i < sentences.size(); ++i) {
        auto words   = tokenize(sentences[i]);
        auto content = remove_stop_words(words);
        if (content.empty()) continue;

        auto tf = term_frequency(content);
        double total = 0.0;
        for (const auto& kv : tf) {
            auto it = idf.find(kv.first);
            if (it != idf.end()) {
                total += kv.second * it->second;
            }
        }
        scores[i] = total / static_cast<double>(content.size());
    }

    return scores;
}

// Build IDF map from a corpus of sentences
static std::unordered_map<std::string, double> build_idf(
    const std::vector<std::string>& sentences
) {
    std::unordered_map<std::string, int> doc_freq;
    int n = static_cast<int>(sentences.size());

    for (const auto& sent : sentences) {
        auto words   = tokenize(sent);
        auto content = remove_stop_words(words);
        // Count each word once per sentence (document)
        std::unordered_map<std::string, bool> seen;
        for (const auto& w : content) {
            if (!seen[w]) {
                doc_freq[w]++;
                seen[w] = true;
            }
        }
    }

    std::unordered_map<std::string, double> idf;
    for (const auto& kv : doc_freq) {
        // Smoothed IDF: log((N+1)/(df+1)) + 1
        idf[kv.first] = std::log(
            static_cast<double>(n + 1) / static_cast<double>(kv.second + 1)
        ) + 1.0;
    }

    return idf;
}

std::vector<std::string> format_bullets(
    const std::vector<std::string>& sentences,
    int max_words
) {
    std::vector<std::string> bullets;
    bullets.reserve(sentences.size());

    for (const auto& sent : sentences) {
        std::istringstream stream(sent);
        std::string word;
        std::vector<std::string> words;
        while (stream >> word && static_cast<int>(words.size()) < max_words) {
            words.push_back(word);
        }

        if (words.empty()) continue;

        std::string bullet;
        for (size_t i = 0; i < words.size(); ++i) {
            if (i > 0) bullet += ' ';
            bullet += words[i];
        }

        // Capitalize first letter
        if (!bullet.empty() && std::islower(static_cast<unsigned char>(bullet[0]))) {
            bullet[0] = static_cast<char>(
                std::toupper(static_cast<unsigned char>(bullet[0]))
            );
        }

        // Remove trailing period for bullet style
        if (!bullet.empty() && bullet.back() == '.') bullet.pop_back();

        bullets.push_back(bullet);
    }

    return bullets;
}

std::vector<std::string> extractive_summarize(
    const std::string& text,
    const SummaryConfig& config
) {
    std::string cleaned   = clean_text(text);
    auto sentences        = split_sentences(cleaned);

    // Filter very short sentences
    sentences.erase(
        std::remove_if(sentences.begin(), sentences.end(),
            [](const std::string& s) { return s.size() < 20; }),
        sentences.end()
    );

    if (sentences.empty()) return {};

    auto idf    = build_idf(sentences);
    auto scores = score_sentences(sentences, idf);

    // Create index array sorted by score descending, preserving original order
    std::vector<size_t> indices(sentences.size());
    for (size_t i = 0; i < indices.size(); ++i) indices[i] = i;

    // Select top N by score
    int n = std::min(config.max_bullets, static_cast<int>(sentences.size()));
    std::partial_sort(
        indices.begin(), indices.begin() + n, indices.end(),
        [&scores](size_t a, size_t b) { return scores[a] > scores[b]; }
    );

    // Re-sort selected indices by original position (document order)
    std::vector<size_t> selected(indices.begin(), indices.begin() + n);
    std::sort(selected.begin(), selected.end());

    std::vector<std::string> top_sentences;
    top_sentences.reserve(n);
    for (size_t idx : selected) {
        top_sentences.push_back(sentences[idx]);
    }

    return format_bullets(top_sentences, config.max_words);
}

} // namespace hellonote
