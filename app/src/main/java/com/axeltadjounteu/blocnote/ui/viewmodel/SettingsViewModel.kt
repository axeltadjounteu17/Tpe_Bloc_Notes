package com.axeltadjounteu.blocnote.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.axeltadjounteu.blocnote.data.PreferencesManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val preferencesManager = PreferencesManager(application)

    val theme: StateFlow<String> =
            preferencesManager.themeFlow.stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(5000),
                    "Système par défaut"
            )

    val textSize: StateFlow<String> =
            preferencesManager.textSizeFlow.stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(5000),
                    "Normale"
            )

    val sortBy: StateFlow<String> =
            preferencesManager.sortByFlow.stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(5000),
                    "Date de modification"
            )

    val showPreview: StateFlow<Boolean> =
            preferencesManager.showPreviewFlow.stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(5000),
                    true
            )

    val autoBackup: StateFlow<Boolean> =
            preferencesManager.autoBackupFlow.stateIn(
                    viewModelScope,
                    SharingStarted.WhileSubscribed(5000),
                    false
            )

    fun setTheme(theme: String) {
        viewModelScope.launch { preferencesManager.setTheme(theme) }
    }

    fun setTextSize(size: String) {
        viewModelScope.launch { preferencesManager.setTextSize(size) }
    }

    fun setSortBy(sortBy: String) {
        viewModelScope.launch { preferencesManager.setSortBy(sortBy) }
    }

    fun setShowPreview(show: Boolean) {
        viewModelScope.launch { preferencesManager.setShowPreview(show) }
    }

    fun setAutoBackup(enabled: Boolean) {
        viewModelScope.launch { preferencesManager.setAutoBackup(enabled) }
    }
}
