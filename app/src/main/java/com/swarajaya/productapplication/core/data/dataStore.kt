package com.swarajaya.productapplication.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.swarajaya.productapplication.utils.AppConstants
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

// Create a DataStore instance at the top level of the file
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = AppConstants.USER_SESSION)

@Singleton
class SessionManager @Inject constructor(@ApplicationContext private val context: Context) {

    // Define a key for the access token
    private val accessTokenKey = stringPreferencesKey(AppConstants.ACCESS_TOKEN)

    // Function to save the access token
    suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[accessTokenKey] = token
        }
    }

    // Function to clear the token (for logout)
    suspend fun clearToken() {
        context.dataStore.edit { preferences ->
            preferences.remove(accessTokenKey)
        }
    }

    // A Flow to observe the token in real-time
    val tokenFlow: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[accessTokenKey]
        }
}
