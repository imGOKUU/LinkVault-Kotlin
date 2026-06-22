package com.fang.linkvault.data.service

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.fang.linkvault.data.local.dataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
companion object {
    private  val TOKEN_KEY = stringPreferencesKey("auth_token")

}
    suspend fun saveToken(token:String){
        context.dataStore.edit{preferences ->
            preferences[TOKEN_KEY] = token
        }
    }

    val tokenFlow : Flow<String?> = context.dataStore.data.map { preferences -> preferences[TOKEN_KEY]}

    suspend fun deleteToken(){
        context.dataStore.edit{preferences ->
            preferences.remove(TOKEN_KEY)
        }
    }


    suspend fun getToken ():String?{
        return context.dataStore.data.first()[TOKEN_KEY]
        }
    }
