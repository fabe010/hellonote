cmake_minimum_required(VERSION 3.22.1)

project("hellonote" CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Release optimizations
set(CMAKE_CXX_FLAGS_RELEASE "-O2 -DNDEBUG")
set(CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -Wall -Wextra -fvisibility=hidden")

# Android log library
find_library(log-lib log)

add_library(
    hellonote
    SHARED
    src/main/cpp/text_processor.cpp
    src/main/cpp/summarizer.cpp
    src/main/cpp/hellonote_jni.cpp
)

target_include_directories(hellonote PRIVATE src/main/cpp)

target_link_libraries(
    hellonote
    ${log-lib}
)
