#include "text_processor.h"
#include <cctype>
#include <sstream>
#include <unordered_set>

namespace hellonote {

// English stop words
static const std::unordered_set<std::string> STOP_WORDS = {
    "a","an","the","is","are","was","were","be","been","being",
    "have","has","had","do","does","did","will","would","could","should",
    "may","might","shall","can","need","dare","ought","used",
    "i","me","my","we","our","you","your","he","him","his",
    "she","her","they","them","their","it","its","this","that",
    "these","those","and","but","or","nor","for","yet","so",
    "at","by","in","of","on","to","up","as","if","then","than",
    "with","from","into","out","over","after","before","about",
    "not","no","any","all","both","each","few","more","most",
    "other","some","such","what","which","who","whom","how","when","where","why"
};

std::string trim(const std::string& s) {
    size_t start = s.find_first_not_of(" \t\r\n");
    if (start == std::string::npos) return "";
    size_t end = s.find_last_not_of(" \t\r\n");
    return s.substr(start, end - start + 1);
}

std::string clean_text(const std::string& text) {
    std::string result;
    result.reserve(text.size());
    bool last_space = false;

    for (unsigned char c : text) {
        if (c == '\t' || c == '\r') {
            if (!last_space) { result += ' '; last_space = true; }
        } else if (c == '\n') {
            // Preserve single newlines as sentence breaks
            if (!result.empty() && result.back() != '\n') result += '\n';
            last_space = false;
        } else if (std::isspace(c)) {
            if (!last_space) { result += ' '; last_space = true; }
        } else {
            result += static_cast<char>(c);
            last_space = false;
        }
    }

    return trim(result);
}

std::string truncate_text(const std::string& text, size_t max_chars) {
    if (text.size() <= max_chars) return text;
    size_t cut = text.rfind(' ', max_chars);
    if (cut == std::string::npos) cut = max_chars;
    return text.substr(0, cut) + "...";
}

std::vector<std::string> split_sentences(const std::string& text) {
    std::vector<std::string> sentences;
    std::string current;

    for (size_t i = 0; i < text.size(); ++i) {
        char c = text[i];
        current += c;

        bool is_terminal = (c == '.' || c == '!' || c == '?');
        bool next_is_space = (i + 1 < text.size() && std::isspace(text[i + 1]));
        bool is_newline = (c == '\n');

        if ((is_terminal && next_is_space) || is_newline) {
            std::string s = trim(current);
            if (s.size() > 10) sentences.push_back(s);
            current.clear();
        }
    }

    if (!current.empty()) {
        std::string s = trim(current);
        if (s.size() > 10) sentences.push_back(s);
    }

    return sentences;
}

std::string normalize_word(const std::string& word) {
    std::string result;
    result.reserve(word.size());
    for (unsigned char c : word) {
        if (std::isalpha(c)) result += static_cast<char>(std::tolower(c));
    }
    return result;
}

std::vector<std::string> tokenize(const std::string& text) {
    std::vector<std::string> tokens;
    std::istringstream stream(text);
    std::string word;
    while (stream >> word) {
        std::string norm = normalize_word(word);
        if (norm.size() >= 2) tokens.push_back(norm);
    }
    return tokens;
}

std::vector<std::string> remove_stop_words(const std::vector<std::string>& words) {
    std::vector<std::string> result;
    result.reserve(words.size());
    for (const auto& w : words) {
        if (STOP_WORDS.find(w) == STOP_WORDS.end()) {
            result.push_back(w);
        }
    }
    return result;
}

std::unordered_map<std::string, double> term_frequency(const std::vector<std::string>& words) {
    std::unordered_map<std::string, double> freq;
    if (words.empty()) return freq;
    for (const auto& w : words) freq[w]++;
    double total = static_cast<double>(words.size());
    for (auto& kv : freq) kv.second /= total;
    return freq;
}

bool is_meaningful(const std::string& text, size_t min_chars) {
    if (text.size() < min_chars) return false;
    // Must contain at least 5 alphabetic characters
    size_t alpha_count = 0;
    for (unsigned char c : text) {
        if (std::isalpha(c)) ++alpha_count;
        if (alpha_count >= 5) return true;
    }
    return false;
}

std::vector<std::string> parse_bullet_response(const std::string& response) {
    std::vector<std::string> bullets;
    std::istringstream stream(response);
    std::string line;

    while (std::getline(stream, line)) {
        line = trim(line);
        if (line.empty()) continue;

        // Strip bullet prefixes: •, -, *, 1., 1)
        if (!line.empty() && (line[0] == '\xe2')) {
            // UTF-8 bullet •  = E2 80 A2
            if (line.size() >= 3 &&
                static_cast<unsigned char>(line[1]) == 0x80 &&
                static_cast<unsigned char>(line[2]) == 0xa2) {
                line = trim(line.substr(3));
            }
        } else if (!line.empty() && (line[0] == '-' || line[0] == '*')) {
            line = trim(line.substr(1));
        } else if (line.size() >= 2 && std::isdigit(line[0]) &&
                   (line[1] == '.' || line[1] == ')')) {
            line = trim(line.substr(2));
        } else if (line.size() >= 3 && std::isdigit(line[0]) &&
                   std::isdigit(line[1]) && line[2] == '.') {
            line = trim(line.substr(3));
        }

        if (line.size() >= 5) {
            // Capitalize first char
            if (std::islower(static_cast<unsigned char>(line[0]))) {
                line[0] = static_cast<char>(std::toupper(static_cast<unsigned char>(line[0])));
            }
            bullets.push_back(line);
        }
    }

    return bullets;
}

} // namespace hellonote
