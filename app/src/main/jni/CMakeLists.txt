cmake_minimum_required(VERSION 3.22.1)
project("ffxitcore")

add_library(native-lib SHARED src/main/jni/native-lib.cpp)

target_include_directories(native-lib PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
target_link_libraries(native-lib log android)
