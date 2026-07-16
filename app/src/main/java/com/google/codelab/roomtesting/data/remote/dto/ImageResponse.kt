package com.google.codelab.roomtesting.data.remote.dto

data class ImageResponse(
    val hits: List<ImageResult>,
    val total: Int,
    val totalHits: Int
)