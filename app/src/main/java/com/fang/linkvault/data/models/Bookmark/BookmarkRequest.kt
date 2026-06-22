package com.fang.linkvault.data.models.Bookmark

data class BookmarkRequest(
    val category: String,
    val note: String,
    val tags: List<String>,
    val title: String,
    val url: String
)