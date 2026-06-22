package com.fang.linkvault.data

import com.fang.linkvault.data.models.Bookmark.BookmarkResponse

interface BookmarkRepository {
    suspend fun createBookmark(
        onSuccess:()->Unit,
        onError: ()->Unit
    )

    suspend fun getBookmark(
        onSuccess:()->Unit,
        onError: ()->Unit
    ):List<BookmarkResponse>
}