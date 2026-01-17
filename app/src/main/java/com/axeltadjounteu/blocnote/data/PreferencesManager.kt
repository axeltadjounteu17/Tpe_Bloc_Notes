package com.axeltadjounteu.blocnote.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferencesManager(private val context: Context) {

    companion object {
        private val THEME_KEY = stringPreferencesKey("theme")
        private val TEXT_SIZE_KEY = stringPreferencesKey("text_size")
        private val SORT_BY_KEY = stringPreferencesKey("sort_by")
        private val SHOW_PREVIEW_KEY = booleanPreferencesKey("show_preview")
        private val AUTO_BACKUP_KEY = booleanPreferencesKey("auto_backup")
    }

    // Theme Flow
    val themeFlow: Flow<String> =
            context.dataStore.data.map { preferences ->
                preferences[THEME_KEY] ?: "Système par défaut"
            }

    suspend fun setTheme(theme: String) {
        context.dataStore.edit { preferences -> preferences[THEME_KEY] = theme }
    }

    // Text Size Flow
    val textSizeFlow: Flow<String> =
            context.dataStore.data.map { preferences -> preferences[TEXT_SIZE_KEY] ?: "Normale" }

    suspend fun setTextSize(size: String) {
        context.dataStore.edit { preferences -> preferences[TEXT_SIZE_KEY] = size }
    }

    // Sort By Flow
    val sortByFlow: Flow<String> =
            context.dataStore.data.map { preferences ->
                preferences[SORT_BY_KEY] ?: "Date de modification"
            }

    suspend fun setSortBy(sortBy: String) {
        context.dataStore.edit { preferences -> preferences[SORT_BY_KEY] = sortBy }
    }

    // Show Preview Flow
    val showPreviewFlow: Flow<Boolean> =
            context.dataStore.data.map { preferences -> preferences[SHOW_PREVIEW_KEY] ?: true }

    suspend fun setShowPreview(show: Boolean) {
        context.dataStore.edit { preferences -> preferences[SHOW_PREVIEW_KEY] = show }
    }

    // Auto Backup Flow
    val autoBackupFlow: Flow<Boolean> =
            context.dataStore.data.map { preferences -> preferences[AUTO_BACKUP_KEY] ?: false }

    suspend fun setAutoBackup(enabled: Boolean) {
        context.dataStore.edit { preferences -> preferences[AUTO_BACKUP_KEY] = enabled }
    }
}
