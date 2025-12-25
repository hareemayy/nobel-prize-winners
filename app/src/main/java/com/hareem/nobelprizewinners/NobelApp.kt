package com.hareem.nobelprizewinners

import android.app.Application
import com.hareem.nobelprizewinners.data.local.NobelDatabase
import com.hareem.nobelprizewinners.data.network.RetrofitClient
import com.hareem.nobelprizewinners.data.preferences.PreferencesManager
import com.hareem.nobelprizewinners.data.repository.NobelRepository

class NobelApp : Application() {
    
    lateinit var database: NobelDatabase
        private set
    
    lateinit var repository: NobelRepository
        private set
    
    lateinit var preferencesManager: PreferencesManager
        private set
    
    override fun onCreate() {
        super.onCreate()
        
        database = NobelDatabase.getDatabase(this)
        preferencesManager = PreferencesManager(this)
        repository = NobelRepository(
            RetrofitClient.apiService,
            database.laureateDao()
        )
    }
}
