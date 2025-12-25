package com.hareem.nobelprizewinners.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.hareem.nobelprizewinners.NobelApp
import com.hareem.nobelprizewinners.data.model.Laureate
import com.hareem.nobelprizewinners.data.preferences.PreferencesManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class NobelViewModel(application: Application) : AndroidViewModel(application) {
    
    private val app = application as NobelApp
    private val repository = app.repository
    private val prefsManager = app.preferencesManager
    
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    private val _laureates = MutableStateFlow<List<Laureate>>(emptyList())
    val laureates: StateFlow<List<Laureate>> = _laureates.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _currentTheme = MutableStateFlow(prefsManager.selectedTheme)
    val currentTheme: StateFlow<String> = _currentTheme.asStateFlow()
    
    private val _isLoggedIn = MutableStateFlow(prefsManager.isLoggedIn)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()
    
    init {
        observeLaureates()
        checkAndFetchData()
    }
    
    private fun observeLaureates() {
        viewModelScope.launch {
            searchQuery.flatMapLatest { query ->
                if (query.isEmpty()) {
                    repository.getAllLaureates()
                } else {
                    repository.searchLaureates(query)
                }
            }.catch { e ->
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }.collect { laureatesList ->
                _laureates.value = laureatesList
                if (laureatesList.isEmpty() && searchQuery.value.isEmpty()) {
                    _uiState.value = UiState.Empty
                } else {
                    _uiState.value = UiState.Success
                }
            }
        }
    }
    
    private fun checkAndFetchData() {
        viewModelScope.launch {
            val count = repository.getLocalLaureatesCount()
            if (count == 0) {
                fetchLaureates()
            }
        }
    }
    
    fun fetchLaureates() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = repository.fetchAndStoreLaureates()
            
            result.onSuccess {
                prefsManager.lastSyncTimestamp = System.currentTimeMillis()
                _uiState.value = UiState.Success
            }.onFailure { error ->
                val count = repository.getLocalLaureatesCount()
                if (count > 0) {
                    _uiState.value = UiState.Success
                } else {
                    _uiState.value = UiState.Error(
                        error.message ?: "Failed to fetch data. Please check your connection."
                    )
                }
            }
        }
    }
    
    fun searchLaureates(query: String) {
        _searchQuery.value = query
    }
    
    fun changeTheme(theme: String) {
        prefsManager.selectedTheme = theme
        _currentTheme.value = theme
    }
    
    fun login(username: String) {
        prefsManager.isLoggedIn = true
        prefsManager.username = username
        _isLoggedIn.value = true
    }
    
    fun logout() {
        prefsManager.clearUserData()
        _isLoggedIn.value = false
        viewModelScope.launch {
            repository.deleteAllLaureates()
        }
    }
    
    fun deleteLaureate(laureate: Laureate) {
        viewModelScope.launch {
            repository.deleteLaureate(laureate)
        }
    }
}

sealed class UiState {
    object Loading : UiState()
    object Success : UiState()
    object Empty : UiState()
    data class Error(val message: String) : UiState()
}
