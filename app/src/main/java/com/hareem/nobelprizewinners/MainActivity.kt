package com.hareem.nobelprizewinners

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hareem.nobelprizewinners.ui.navigation.NavigationGraph
import com.hareem.nobelprizewinners.ui.theme.NobelPrizeWinnersTheme
import com.hareem.nobelprizewinners.ui.viewmodel.NobelViewModel

class MainActivity : ComponentActivity() {
    
    private val viewModel: NobelViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            val currentTheme by viewModel.currentTheme.collectAsStateWithLifecycle()
            
            NobelPrizeWinnersTheme(theme = currentTheme) {
                NavigationGraph(viewModel = viewModel)
            }
        }
    }
    
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        // State is persisted via SharedPreferences and Room
        // ViewModel survives configuration changes
    }
}
