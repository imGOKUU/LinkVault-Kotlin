package com.fang.linkvault

import com.fang.linkvault.data.BookmarkRepository
import com.fang.linkvault.data.BookmarkRepositoryImpl
import com.fang.linkvault.data.service.AuthService
import com.google.gson.annotations.Since
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
        internal interface DataModule{
            @Binds
            @Singleton
            fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository
    @Binds
    @Singleton
    fun bindBookmarkRepository(bookmarkRepositoryImpl: BookmarkRepositoryImpl): BookmarkRepository
        }