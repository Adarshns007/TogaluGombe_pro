package com.mindmatrix.togalugombe.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.mindmatrix.togalugombe.util.AppLanguage
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "settings")

/**
 * Persists user language preference. DataStore was chosen over SharedPreferences
 * because it exposes a Flow natively and is non-blocking.
 */
@Singleton
class PreferencesManager @Inject constructor(@ApplicationContext private val context: Context) {

    private val keyLanguage: Preferences.Key<String> = stringPreferencesKey("language")

    val language: Flow<AppLanguage> = context.dataStore.data
        .map { prefs -> AppLanguage.fromTag(prefs[keyLanguage]) }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[keyLanguage] = language.tag }
    }
}
