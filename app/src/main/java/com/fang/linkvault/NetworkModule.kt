package com.fang.linkvault

import com.fang.linkvault.data.service.AuthInterceptor
import com.fang.linkvault.data.service.AuthService
import com.fang.linkvault.data.service.BookmarkService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://10.0.2.2:3000/api/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

@Provides
@Singleton
fun provideAuthInterceptor(
    authInterceptor: AuthInterceptor
): OkHttpClient {
return OkHttpClient.Builder().addInterceptor(authInterceptor).build()
}
    @Provides
    @Singleton
    fun provideAuthService(
        retrofit: Retrofit
    ): AuthService {
        return retrofit.create(AuthService::class.java)
    }
    @Provides
    @Singleton
    fun provideBookmarkService(
        retrofit: Retrofit
    ): BookmarkService =
        retrofit.create(BookmarkService::class.java)
}
