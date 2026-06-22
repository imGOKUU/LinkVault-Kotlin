package com.fang.linkvault.data

import com.fang.linkvault.data.models.Bookmark.BookmarkRequest
import com.fang.linkvault.data.models.Bookmark.BookmarkResponse
import com.fang.linkvault.data.service.BookmarkService
import java.lang.Exception
import javax.inject.Inject

internal class BookmarkRepositoryImpl @Inject constructor(
    private val bookmarkService: BookmarkService
) : BookmarkRepository {
    override suspend fun createBookmark(onSuccess: () -> Unit, onError: () -> Unit) {
      try {
          bookmarkService.createBookmark(
              BookmarkRequest(
                  "category",
                  "note",
                  listOf("tag"),
                  "title",
                  "www.google.com"
              )
          )
      }catch (e: Exception){
          println("Failed to create bookmark : ${e.message}")
      }
    }

    override suspend fun getBookmark(
        onSuccess: () -> Unit,
        onError: () -> Unit
    ): List<BookmarkResponse> {
        try {
            val response = bookmarkService.getBookmarks()
            if (response.isSuccessful) {
                println("Success getting bookmark : ${response.body()}")
            }
            return response.body()?: emptyList()
        } catch (e: kotlin.Exception) {
            println("Failed to get bookmark : ${e.message}")
        }
        return emptyList()
    }
}