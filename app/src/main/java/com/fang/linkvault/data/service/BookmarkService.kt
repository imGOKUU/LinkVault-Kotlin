package com.fang.linkvault.data.service


import com.fang.linkvault.CREATE_BOOKMARK
import com.fang.linkvault.GET_BOOKMARKS
import com.fang.linkvault.data.models.Bookmark.BookmarkRequest
import com.fang.linkvault.data.models.Bookmark.BookmarkResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface BookmarkService {
    @GET(GET_BOOKMARKS)
    suspend fun getBookmarks(
        @Query("page") page:Int =1,
        @Query("limit") limit:Int = 10
    ): Response<List<BookmarkResponse>>

    @POST(CREATE_BOOKMARK)
    suspend fun createBookmark(
        @Body req: BookmarkRequest
    ): Response<BookmarkResponse>
}