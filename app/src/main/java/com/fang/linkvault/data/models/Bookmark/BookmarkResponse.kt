package com.fang.linkvault.data.models.Bookmark

data class BookmarkResponse(
    val __v: Int,
    val _id: String,
    val category: String,
    val createdAt: String,
    val note: String,
    val tags: List<String>,
    val title: String,
    val updatedAt: String,
    val url: String,
    val user: String
)