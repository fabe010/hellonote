#include <jni.h>
#include <android/log.h>
#include <string>
#include "text_processor.h"
#include "summarizer.h"

#define LOG_TAG "HelloNoteNative"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

// Helper: jstring → std::string (UTF-8)
static std::string jstring_to_string(JNIEnv* env, jstring jstr) {
    if (!jstr) return {};
    const char* chars = env->GetStringUTFChars(jstr, nullptr);
    if (!chars) return {};
    std::string result(chars);
    env->ReleaseStringUTFChars(jstr, chars);
    return result;
}

// Helper: std::string → jstring
static jstring string_to_jstring(JNIEnv* env, const std::string& str) {
    return env->NewStringUTF(str.c_str());
}

// Helper: vector<string> → jobjectArray
static jobjectArray vector_to_jarray(JNIEnv* env, const std::vector<std::string>& vec) {
    jclass stringClass = env->FindClass("java/lang/String");
    jobjectArray arr = env->NewObjectArray(
        static_cast<jsize>(vec.size()), stringClass, nullptr
    );
    for (size_t i = 0; i < vec.size(); ++i) {
        jstring s = env->NewStringUTF(vec[i].c_str());
        env->SetObjectArrayElement(arr, static_cast<jsize>(i), s);
        env->DeleteLocalRef(s);
    }
    return arr;
}

extern "C" {

// bool NativeProcessor.isMeaningfulText(String text)
JNIEXPORT jboolean JNICALL
Java_com_hellonote_native_NativeProcessor_isMeaningfulText(
    JNIEnv* env, jobject /* this */, jstring jtext
) {
    std::string text = jstring_to_string(env, jtext);
    return static_cast<jboolean>(hellonote::is_meaningful(text));
}

// String NativeProcessor.cleanText(String text)
JNIEXPORT jstring JNICALL
Java_com_hellonote_native_NativeProcessor_cleanText(
    JNIEnv* env, jobject /* this */, jstring jtext
) {
    std::string text = jstring_to_string(env, jtext);
    std::string cleaned = hellonote::clean_text(text);
    return string_to_jstring(env, cleaned);
}

// String NativeProcessor.truncateText(String text, int maxChars)
JNIEXPORT jstring JNICALL
Java_com_hellonote_native_NativeProcessor_truncateText(
    JNIEnv* env, jobject /* this */, jstring jtext, jint maxChars
) {
    std::string text = jstring_to_string(env, jtext);
    std::string truncated = hellonote::truncate_text(text, static_cast<size_t>(maxChars));
    return string_to_jstring(env, truncated);
}

// String[] NativeProcessor.parseBullets(String aiResponse)
JNIEXPORT jobjectArray JNICALL
Java_com_hellonote_native_NativeProcessor_parseBullets(
    JNIEnv* env, jobject /* this */, jstring jresponse
) {
    std::string response = jstring_to_string(env, jresponse);
    auto bullets = hellonote::parse_bullet_response(response);
    LOGD("parseBullets: extracted %zu bullets", bullets.size());
    return vector_to_jarray(env, bullets);
}

// String[] NativeProcessor.extractiveSummarize(String text, int maxBullets, int maxWords)
JNIEXPORT jobjectArray JNICALL
Java_com_hellonote_native_NativeProcessor_extractiveSummarize(
    JNIEnv* env, jobject /* this */,
    jstring jtext, jint maxBullets, jint maxWords
) {
    std::string text = jstring_to_string(env, jtext);

    if (!hellonote::is_meaningful(text)) {
        LOGD("extractiveSummarize: text not meaningful, returning empty");
        jclass stringClass = env->FindClass("java/lang/String");
        return env->NewObjectArray(0, stringClass, nullptr);
    }

    hellonote::SummaryConfig config;
    config.max_bullets = static_cast<int>(maxBullets);
    config.max_words   = static_cast<int>(maxWords);

    auto bullets = hellonote::extractive_summarize(text, config);
    LOGD("extractiveSummarize: produced %zu bullets", bullets.size());
    return vector_to_jarray(env, bullets);
}

} // extern "C"
